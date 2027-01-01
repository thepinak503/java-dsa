package com.dsa.stage20.concurrency;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class ForkJoinSum {
    public static final int DEFAULT_THRESHOLD = 4096;
    private static final long TIMEOUT_SECONDS = 10L;

    private ForkJoinSum() {
    }

    public static long sum(long[] values) {
        return sum(values, DEFAULT_THRESHOLD);
    }

    public static long sum(long[] values, int threshold) {
        if (values == null) {
            throw new NullPointerException("values must not be null");
        }
        if (threshold <= 0) {
            throw new IllegalArgumentException("threshold must be positive");
        }
        if (values.length == 0) {
            return 0L;
        }
        ForkJoinPool pool = new ForkJoinPool(4);
        try {
            Future<Long> future = pool.submit(new SumTask(values, 0, values.length, threshold));
            return future.get(TIMEOUT_SECONDS, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("sum interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("sum failed", e.getCause());
        } catch (TimeoutException e) {
            throw new IllegalStateException("sum timed out");
        } finally {
            pool.shutdownNow();
        }
    }

    private static final class SumTask extends RecursiveTask<Long> {
        private final long[] values;
        private final int from;
        private final int to;
        private final int threshold;

        private SumTask(long[] values, int from, int to, int threshold) {
            this.values = values;
            this.from = from;
            this.to = to;
            this.threshold = threshold;
        }

        @Override
        protected Long compute() {
            int length = to - from;
            if (length <= threshold) {
                long sum = 0L;
                for (int index = from; index < to; index++) {
                    sum += values[index];
                }
                return sum;
            }
            int middle = from + length / 2;
            SumTask left = new SumTask(values, from, middle, threshold);
            SumTask right = new SumTask(values, middle, to, threshold);
            left.fork();
            long rightResult = right.compute();
            return left.join() + rightResult;
        }
    }
}
