package com.dsa.stage20.concurrency;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public final class ConditionBoundedBuffer {
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();
    private final Integer[] items;
    private int head;
    private int tail;
    private int count;

    public ConditionBoundedBuffer(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.items = new Integer[capacity];
    }

    public void put(Integer value) throws InterruptedException {
        Objects.requireNonNull(value, "value must not be null");
        lock.lock();
        try {
            while (count == items.length) {
                notFull.await();
            }
            enqueue(value);
        } finally {
            lock.unlock();
        }
    }

    public boolean offer(Integer value, long timeout, TimeUnit unit) throws InterruptedException {
        Objects.requireNonNull(value, "value must not be null");
        Objects.requireNonNull(unit, "unit must not be null");
        if (timeout < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        }
        long remainingNanos = unit.toNanos(timeout);
        lock.lock();
        try {
            while (count == items.length) {
                if (remainingNanos <= 0L) {
                    return false;
                }
                remainingNanos = notFull.awaitNanos(remainingNanos);
            }
            enqueue(value);
            return true;
        } finally {
            lock.unlock();
        }
    }

    public Integer take() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                notEmpty.await();
            }
            return dequeue();
        } finally {
            lock.unlock();
        }
    }

    public Integer poll(long timeout, TimeUnit unit) throws InterruptedException {
        Objects.requireNonNull(unit, "unit must not be null");
        if (timeout < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        }
        long remainingNanos = unit.toNanos(timeout);
        lock.lock();
        try {
            while (count == 0) {
                if (remainingNanos <= 0L) {
                    return null;
                }
                remainingNanos = notEmpty.awaitNanos(remainingNanos);
            }
            return dequeue();
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

    public int capacity() {
        return items.length;
    }

    private void enqueue(Integer value) {
        items[tail] = value;
        tail = (tail + 1) % items.length;
        count++;
        notEmpty.signal();
    }

    private Integer dequeue() {
        Integer value = items[head];
        items[head] = null;
        head = (head + 1) % items.length;
        count--;
        notFull.signal();
        return value;
    }
}
