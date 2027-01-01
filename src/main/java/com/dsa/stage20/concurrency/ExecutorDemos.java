package com.dsa.stage20.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class ExecutorDemos {

    private ExecutorDemos() {
    }

    public static List<Integer> squares(List<Integer> inputs, int parallelism, long timeoutMillis) {
        validate(inputs, parallelism, timeoutMillis);
        ExecutorService executor = Executors.newFixedThreadPool(parallelism);
        try {
            List<Future<Integer>> futures = new ArrayList<>(inputs.size());
            for (Integer input : inputs) {
                if (input == null) {
                    throw new NullPointerException("inputs must not contain null");
                }
                futures.add(executor.submit(() -> input * input));
            }
            return collect(futures, timeoutMillis);
        } finally {
            shutdown(executor);
        }
    }

    public static List<Integer> squaresInvokeAll(List<Integer> inputs, int parallelism, long timeoutMillis) {
        validate(inputs, parallelism, timeoutMillis);
        ExecutorService executor = Executors.newFixedThreadPool(parallelism);
        try {
            List<Callable<Integer>> tasks = new ArrayList<>(inputs.size());
            for (Integer input : inputs) {
                if (input == null) {
                    throw new NullPointerException("inputs must not contain null");
                }
                tasks.add(() -> input * input);
            }
            List<Future<Integer>> futures = executor.invokeAll(tasks, timeoutMillis, TimeUnit.MILLISECONDS);
            long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
            List<Integer> results = new ArrayList<>(futures.size());
            for (Future<Integer> future : futures) {
                long remaining = Math.max(0L, deadline - System.nanoTime());
                results.add(future.get(remaining, TimeUnit.NANOSECONDS));
            }
            return List.copyOf(results);
        } catch (TimeoutException e) {
            throw new IllegalStateException("task timed out");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("squaresInvokeAll interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("task failed", e.getCause());
        } finally {
            shutdown(executor);
        }
    }

    public static long sumRange(long fromInclusive, long toExclusive, int parallelism, long timeoutMillis) {
        if (fromInclusive > toExclusive) {
            throw new IllegalArgumentException("fromInclusive must not exceed toExclusive");
        }
        if (parallelism <= 0) {
            throw new IllegalArgumentException("parallelism must be positive");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        if (fromInclusive == toExclusive) {
            return 0L;
        }
        ExecutorService executor = Executors.newFixedThreadPool(parallelism);
        try {
            long length = toExclusive - fromInclusive;
            int chunks = (int) Math.min(parallelism, length);
            long chunkSize = (length + chunks - 1) / chunks;
            List<Callable<Long>> tasks = new ArrayList<>(chunks);
            for (int i = 0; i < chunks; i++) {
                long start = fromInclusive + i * chunkSize;
                long end = Math.min(toExclusive, start + chunkSize);
                if (start < end) {
                    tasks.add(() -> sumSequentially(start, end));
                }
            }
            List<Future<Long>> futures = executor.invokeAll(tasks, timeoutMillis, TimeUnit.MILLISECONDS);
            long total = 0L;
            for (Future<Long> future : futures) {
                if (future.isCancelled()) {
                    throw new IllegalStateException("sumRange timed out");
                }
                total += future.get();
            }
            return total;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("sumRange interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("sumRange failed", e.getCause());
        } finally {
            shutdown(executor);
        }
    }

    private static long sumSequentially(long fromInclusive, long toExclusive) {
        long sum = 0L;
        for (long value = fromInclusive; value < toExclusive; value++) {
            sum += value;
        }
        return sum;
    }

    private static List<Integer> collect(List<Future<Integer>> futures, long timeoutMillis) {
        long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        List<Integer> results = new ArrayList<>(futures.size());
        try {
            for (Future<Integer> future : futures) {
                long remaining = Math.max(0L, deadline - System.nanoTime());
                results.add(future.get(remaining, TimeUnit.NANOSECONDS));
            }
        } catch (TimeoutException e) {
            throw new IllegalStateException("task timed out");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("task interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("task failed", e.getCause());
        }
        return List.copyOf(results);
    }

    private static void validate(List<Integer> inputs, int parallelism, long timeoutMillis) {
        if (inputs == null) {
            throw new NullPointerException("inputs must not be null");
        }
        if (parallelism <= 0) {
            throw new IllegalArgumentException("parallelism must be positive");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
    }

    private static void shutdown(ExecutorService executor) {
        executor.shutdownNow();
    }
}
