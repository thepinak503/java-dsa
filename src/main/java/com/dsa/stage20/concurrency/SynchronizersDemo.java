package com.dsa.stage20.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class SynchronizersDemo {

    private SynchronizersDemo() {
    }

    public record PermitRun(int totalIncrements, int maxObservedConcurrency) {
    }

    public static int countDownLatchCoordination(int workers, int incrementsPerWorker, long timeoutMillis) {
        if (workers <= 0) {
            throw new IllegalArgumentException("workers must be positive");
        }
        if (incrementsPerWorker < 0) {
            throw new IllegalArgumentException("incrementsPerWorker must be non-negative");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        ExecutorService executor = Executors.newFixedThreadPool(workers);
        CountDownLatch ready = new CountDownLatch(workers);
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger total = new AtomicInteger();
        try {
            List<Future<?>> futures = new ArrayList<>(workers);
            for (int worker = 0; worker < workers; worker++) {
                futures.add(executor.submit(() -> {
                    ready.countDown();
                    try {
                        if (!start.await(timeoutMillis, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("start signal timed out");
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("worker interrupted", e);
                    }
                    for (int i = 0; i < incrementsPerWorker; i++) {
                        total.incrementAndGet();
                    }
                }));
            }
            if (!ready.await(timeoutMillis, TimeUnit.MILLISECONDS)) {
                throw new IllegalStateException("workers did not become ready");
            }
            start.countDown();
            for (Future<?> future : futures) {
                future.get(timeoutMillis, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("coordination interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("coordination failed", e.getCause());
        } catch (TimeoutException e) {
            throw new IllegalStateException("coordination timed out");
        } finally {
            executor.shutdownNow();
        }
        return total.get();
    }

    public static PermitRun semaphorePermits(int permits, int workers, int incrementsPerWorker, long timeoutMillis) {
        if (permits <= 0) {
            throw new IllegalArgumentException("permits must be positive");
        }
        if (workers <= 0) {
            throw new IllegalArgumentException("workers must be positive");
        }
        if (incrementsPerWorker < 0) {
            throw new IllegalArgumentException("incrementsPerWorker must be non-negative");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        Semaphore semaphore = new Semaphore(permits, true);
        AtomicInteger total = new AtomicInteger();
        AtomicInteger active = new AtomicInteger();
        AtomicInteger maxObserved = new AtomicInteger();
        ExecutorService executor = Executors.newFixedThreadPool(workers);
        try {
            List<Future<?>> futures = new ArrayList<>(workers);
            for (int worker = 0; worker < workers; worker++) {
                futures.add(executor.submit(() -> {
                    try {
                        if (!semaphore.tryAcquire(timeoutMillis, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("permit acquisition timed out");
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("worker interrupted", e);
                    }
                    try {
                        int current = active.incrementAndGet();
                        maxObserved.accumulateAndGet(current, Math::max);
                        for (int i = 0; i < incrementsPerWorker; i++) {
                            total.incrementAndGet();
                        }
                    } finally {
                        active.decrementAndGet();
                        semaphore.release();
                    }
                }));
            }
            for (Future<?> future : futures) {
                future.get(timeoutMillis, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("semaphore coordination interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("semaphore coordination failed", e.getCause());
        } catch (TimeoutException e) {
            throw new IllegalStateException("semaphore coordination timed out");
        } finally {
            executor.shutdownNow();
        }
        return new PermitRun(total.get(), maxObserved.get());
    }

    public static int cyclicBarrierRounds(int parties, int rounds, long timeoutMillis) {
        if (parties <= 0) {
            throw new IllegalArgumentException("parties must be positive");
        }
        if (rounds < 0) {
            throw new IllegalArgumentException("rounds must be non-negative");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        CyclicBarrier barrier = new CyclicBarrier(parties);
        ExecutorService executor = Executors.newFixedThreadPool(parties);
        try {
            List<Callable<Integer>> tasks = new ArrayList<>(parties);
            for (int party = 0; party < parties; party++) {
                tasks.add(() -> {
                    int completed = 0;
                    for (int round = 0; round < rounds; round++) {
                        barrier.await(timeoutMillis, TimeUnit.MILLISECONDS);
                        completed++;
                    }
                    return completed;
                });
            }
            List<Future<Integer>> futures = executor.invokeAll(tasks);
            int total = 0;
            for (Future<Integer> future : futures) {
                total += future.get(timeoutMillis, TimeUnit.MILLISECONDS);
            }
            return total;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("barrier interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("barrier failed", e.getCause());
        } catch (TimeoutException e) {
            throw new IllegalStateException("barrier timed out");
        } finally {
            executor.shutdownNow();
        }
    }
}
