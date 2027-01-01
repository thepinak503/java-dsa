package com.dsa.stage20.concurrency;

public final class SynchronizedCounter {
    private int count;

    public synchronized void increment() {
        count++;
    }

    public synchronized void add(int delta) {
        count += delta;
    }

    public synchronized int get() {
        return count;
    }

    public synchronized int getAndReset() {
        int current = count;
        count = 0;
        return current;
    }
}
