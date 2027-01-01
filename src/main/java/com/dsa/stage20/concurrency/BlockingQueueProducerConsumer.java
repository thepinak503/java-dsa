package com.dsa.stage20.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class BlockingQueueProducerConsumer {
    public static final int POISON_PILL = -1;

    private BlockingQueueProducerConsumer() {
    }

    public record RunResult(int produced, int consumed, long sum) {
    }

    private record Consumption(int count, long sum) {
    }

    public static RunResult process(int producerCount, int itemsPerProducer, int consumerCount, int capacity, long timeoutMillis) {
        if (producerCount <= 0) {
            throw new IllegalArgumentException("producerCount must be positive");
        }
        if (itemsPerProducer < 0) {
            throw new IllegalArgumentException("itemsPerProducer must be non-negative");
        }
        if (consumerCount <= 0) {
            throw new IllegalArgumentException("consumerCount must be positive");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(capacity);
        AtomicInteger activeProducers = new AtomicInteger(producerCount);
        ExecutorService executor = Executors.newFixedThreadPool(producerCount + consumerCount);
        try {
            List<Future<Consumption>> consumerFutures = new ArrayList<>(consumerCount);
            for (int consumer = 0; consumer < consumerCount; consumer++) {
                consumerFutures.add(executor.submit(() -> consume(queue, timeoutMillis)));
            }
            List<Future<Integer>> producerFutures = new ArrayList<>(producerCount);
            for (int producer = 0; producer < producerCount; producer++) {
                producerFutures.add(executor.submit(
                        () -> produce(queue, itemsPerProducer, consumerCount, activeProducers, timeoutMillis)));
            }
            int produced = 0;
            for (Future<Integer> future : producerFutures) {
                produced += future.get(timeoutMillis, TimeUnit.MILLISECONDS);
            }
            int consumed = 0;
            long sum = 0L;
            for (Future<Consumption> future : consumerFutures) {
                Consumption consumption = future.get(timeoutMillis, TimeUnit.MILLISECONDS);
                consumed += consumption.count();
                sum += consumption.sum();
            }
            return new RunResult(produced, consumed, sum);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("process interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("process failed", e.getCause());
        } catch (TimeoutException e) {
            throw new IllegalStateException("process timed out");
        } finally {
            executor.shutdownNow();
        }
    }

    private static int produce(BlockingQueue<Integer> queue, int itemsPerProducer, int consumerCount,
                               AtomicInteger activeProducers, long timeoutMillis) throws InterruptedException {
        int produced = 0;
        try {
            for (int value = 0; value < itemsPerProducer; value++) {
                if (!queue.offer(value, timeoutMillis, TimeUnit.MILLISECONDS)) {
                    throw new IllegalStateException("producer timed out while enqueuing");
                }
                produced++;
            }
        } finally {
            if (activeProducers.decrementAndGet() == 0) {
                for (int consumer = 0; consumer < consumerCount; consumer++) {
                    if (!queue.offer(POISON_PILL, timeoutMillis, TimeUnit.MILLISECONDS)) {
                        throw new IllegalStateException("unable to enqueue poison pill");
                    }
                }
            }
        }
        return produced;
    }

    private static Consumption consume(BlockingQueue<Integer> queue, long timeoutMillis) throws InterruptedException {
        int count = 0;
        long sum = 0L;
        while (true) {
            Integer item = queue.poll(timeoutMillis, TimeUnit.MILLISECONDS);
            if (item == null) {
                throw new IllegalStateException("consumer timed out while waiting for an item");
            }
            if (item == POISON_PILL) {
                return new Consumption(count, sum);
            }
            count++;
            sum += item;
        }
    }
}
