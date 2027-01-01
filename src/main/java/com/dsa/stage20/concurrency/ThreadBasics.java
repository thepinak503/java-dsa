package com.dsa.stage20.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class ThreadBasics {

    private ThreadBasics() {
    }

    public static final class CountingThread extends Thread {
        private final int iterations;
        private final AtomicInteger counter;

        public CountingThread(String name, int iterations, AtomicInteger counter) {
            super(name);
            if (iterations < 0) {
                throw new IllegalArgumentException("iterations must be non-negative");
            }
            if (counter == null) {
                throw new NullPointerException("counter must not be null");
            }
            this.iterations = iterations;
            this.counter = counter;
        }

        @Override
        public void run() {
            for (int i = 0; i < iterations; i++) {
                counter.incrementAndGet();
            }
        }
    }

    private static final class RunnableThread extends Thread {
        private final Runnable task;

        private RunnableThread(String name, Runnable task) {
            super(name);
            this.task = task;
        }

        @Override
        public void run() {
            task.run();
        }
    }

    public static Thread startRunnable(String name, Runnable task) {
        if (name == null) {
            throw new NullPointerException("name must not be null");
        }
        if (task == null) {
            throw new NullPointerException("task must not be null");
        }
        Thread thread = new RunnableThread(name, task);
        thread.start();
        return thread;
    }

    public static List<Thread> startCountingThreads(String prefix, int threadCount, int iterations, AtomicInteger counter) {
        if (prefix == null) {
            throw new NullPointerException("prefix must not be null");
        }
        if (threadCount < 0) {
            throw new IllegalArgumentException("threadCount must be non-negative");
        }
        if (iterations < 0) {
            throw new IllegalArgumentException("iterations must be non-negative");
        }
        if (counter == null) {
            throw new NullPointerException("counter must not be null");
        }
        List<Thread> threads = new ArrayList<>(threadCount);
        for (int i = 0; i < threadCount; i++) {
            threads.add(new CountingThread(prefix + "-" + i, iterations, counter));
        }
        for (Thread thread : threads) {
            thread.start();
        }
        return List.copyOf(threads);
    }

    public static boolean awaitThread(Thread thread, long timeoutMillis) {
        if (thread == null) {
            throw new NullPointerException("thread must not be null");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        try {
            thread.join(timeoutMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
        return !thread.isAlive();
    }

    public static boolean awaitAll(List<Thread> threads, long timeoutMillis) {
        if (threads == null) {
            throw new NullPointerException("threads must not be null");
        }
        if (timeoutMillis < 0) {
            throw new IllegalArgumentException("timeoutMillis must be non-negative");
        }
        long deadlineNanos = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        for (Thread thread : threads) {
            if (thread == null) {
                throw new NullPointerException("threads must not contain null");
            }
            if (!thread.isAlive()) {
                continue;
            }
            long remainingNanos = deadlineNanos - System.nanoTime();
            if (remainingNanos <= 0) {
                return false;
            }
            long waitMillis = TimeUnit.NANOSECONDS.toMillis(remainingNanos);
            if (waitMillis <= 0) {
                waitMillis = 1;
            }
            try {
                thread.join(waitMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
            if (thread.isAlive()) {
                return false;
            }
        }
        return true;
    }
}
