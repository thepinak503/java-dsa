package com.dsa.stage20.concurrency;

import java.util.concurrent.locks.ReentrantLock;

public final class ReentrantLockCounter {
    private final ReentrantLock lock = new ReentrantLock();
    private int count;

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public void add(int delta) {
        lock.lock();
        try {
            count += delta;
        } finally {
            lock.unlock();
        }
    }

    public int get() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

    public int incrementTwiceReentrantly() {
        lock.lock();
        try {
            increment();
            increment();
            return get();
        } finally {
            lock.unlock();
        }
    }
}
