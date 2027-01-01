package com.dsa.stage20.concurrency;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.Consumer;

public final class ConcurrentCollectionsDemo {

    private ConcurrentCollectionsDemo() {
    }

    public static Map<String, Integer> wordCounts(List<String> words) {
        if (words == null) {
            throw new NullPointerException("words must not be null");
        }
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        for (String word : words) {
            if (word == null) {
                throw new NullPointerException("words must not contain null");
            }
            counts.merge(word, 1, Integer::sum);
        }
        return Map.copyOf(counts);
    }

    public static Map<String, Long> concurrentWordCounts(List<String> words, int threads, long timeoutMillis) {
        if (words == null) {
            throw new NullPointerException("words must not be null");
        }
        if (threads <= 0) {
            throw new IllegalArgumentException("threads must be positive");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        List<String> snapshot = List.copyOf(words);
        if (snapshot.isEmpty()) {
            return Map.of();
        }
        ConcurrentHashMap<String, LongAdder> counts = new ConcurrentHashMap<>();
        runInSlices(snapshot, threads, timeoutMillis, slice -> {
            for (String word : slice) {
                counts.computeIfAbsent(word, key -> new LongAdder()).increment();
            }
        });
        Map<String, Long> totals = new LinkedHashMap<>();
        for (Map.Entry<String, LongAdder> entry : counts.entrySet()) {
            totals.put(entry.getKey(), entry.getValue().sum());
        }
        return Map.copyOf(totals);
    }

    public static List<String> copyOnWriteAppend(List<String> words, int threads, long timeoutMillis) {
        if (words == null) {
            throw new NullPointerException("words must not be null");
        }
        if (threads <= 0) {
            throw new IllegalArgumentException("threads must be positive");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        List<String> snapshot = List.copyOf(words);
        if (snapshot.isEmpty()) {
            return List.of();
        }
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        runInSlices(snapshot, threads, timeoutMillis, list::addAll);
        return List.copyOf(list);
    }

    private static void runInSlices(List<String> snapshot, int threads, long timeoutMillis, Consumer<List<String>> action) {
        int workerCount = Math.min(threads, snapshot.size());
        int chunkSize = (snapshot.size() + workerCount - 1) / workerCount;
        ExecutorService executor = Executors.newFixedThreadPool(workerCount);
        try {
            List<Future<?>> futures = new ArrayList<>(workerCount);
            for (int worker = 0; worker < workerCount; worker++) {
                int from = Math.min(snapshot.size(), worker * chunkSize);
                int to = Math.min(snapshot.size(), from + chunkSize);
                List<String> slice = List.copyOf(snapshot.subList(from, to));
                futures.add(executor.submit(() -> action.accept(slice)));
            }
            for (Future<?> future : futures) {
                future.get(timeoutMillis, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("collection task interrupted", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("collection task failed", e.getCause());
        } catch (TimeoutException e) {
            throw new IllegalStateException("collection task timed out");
        } finally {
            executor.shutdownNow();
        }
    }
}
