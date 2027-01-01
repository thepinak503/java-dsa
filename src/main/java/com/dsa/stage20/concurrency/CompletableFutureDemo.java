package com.dsa.stage20.concurrent;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class CompletableFutureDemo {

    private CompletableFutureDemo() {
    }

    public static CompletableFuture<Integer> transform(int value, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("executor must not be null");
        }
        return CompletableFuture.supplyAsync(() -> value + 1, executor)
                .thenApply(incremented -> incremented * 3);
    }

    public static CompletableFuture<Integer> combine(int left, int right, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("executor must not be null");
        }
        CompletableFuture<Integer> leftSquare = CompletableFuture.supplyAsync(() -> left * left, executor);
        CompletableFuture<Integer> rightSquare = CompletableFuture.supplyAsync(() -> right * right, executor);
        return leftSquare.thenCombine(rightSquare, Integer::sum);
    }

    public static List<Integer> runAll(List<Integer> inputs, Executor executor, long timeoutMillis) {
        if (inputs == null) {
            throw new NullPointerException("inputs must not be null");
        }
        if (executor == null) {
            throw new NullPointerException("executor must not be null");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        List<CompletableFuture<Integer>> futures = new ArrayList<>(inputs.size());
        for (Integer input : inputs) {
            if (input == null) {
                throw new NullPointerException("inputs must not contain null");
            }
            futures.add(CompletableFuture.supplyAsync(() -> input * input, executor));
        }
        CompletableFuture<Void> allDone = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
        try {
            allDone.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            cancelAll(futures);
            throw new IllegalStateException("runAll timed out");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            cancelAll(futures);
            throw new IllegalStateException("runAll interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("runAll failed", e.getCause());
        }
        List<Integer> results = new ArrayList<>(futures.size());
        for (CompletableFuture<Integer> future : futures) {
            results.add(future.join());
        }
        return List.copyOf(results);
    }

    public static CompletableFuture<Integer> recover(boolean shouldFail, int fallback, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("executor must not be null");
        }
        return CompletableFuture.supplyAsync(() -> {
            if (shouldFail) {
                throw new IllegalStateException("simulated failure");
            }
            return fallback * 2;
        }, executor).exceptionally(error -> fallback);
    }

    private static void cancelAll(List<CompletableFuture<Integer>> futures) {
        for (CompletableFuture<Integer> future : futures) {
            future.cancel(true);
        }
    }
}
