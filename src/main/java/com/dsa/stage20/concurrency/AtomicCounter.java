package com.dsa.stage20.concurrency;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;

public final class AtomicCounter {
    private final AtomicInteger counter;
    private final AtomicLong total;
    private final LongAdder adder = new LongAdder();

    public AtomicCounter() {
        this(0);
    }

    public AtomicCounter(int initialValue) {
        this.counter = new AtomicInteger(initialValue);
        this.total = new AtomicLong(initialValue);
        this.adder.add(initialValue);
    }

    public void increment() {
        counter.incrementAndGet();
        total.incrementAndGet();
        adder.increment();
    }

    public void add(int delta) {
        counter.addAndGet(delta);
        total.addAndGet(delta);
        adder.add(delta);
    }

    public int get() {
        return counter.get();
    }

    public long total() {
        return total.get();
    }

    public long adderSum() {
        return adder.sum();
    }
}
