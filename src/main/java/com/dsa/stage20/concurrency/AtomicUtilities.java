package com.dsa.stage20.concurrency;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;

public final class AtomicUtilities {

    private AtomicUtilities() {
    }

    public static int raiseToAtLeast(AtomicInteger value, int floor) {
        if (value == null) {
            throw new NullPointerException("value must not be null");
        }
        return value.accumulateAndGet(floor, Math::max);
    }

    public static int addAccumulated(AtomicInteger value, int delta) {
        if (value == null) {
            throw new NullPointerException("value must not be null");
        }
        return value.accumulateAndGet(delta, Integer::sum);
    }

    public static boolean compareAndSet(AtomicInteger value, int expected, int update) {
        if (value == null) {
            throw new NullPointerException("value must not be null");
        }
        return value.compareAndSet(expected, update);
    }

    public static int incrementWithCasLoop(AtomicInteger value) {
        if (value == null) {
            throw new NullPointerException("value must not be null");
        }
        while (true) {
            int current = value.get();
            int next = current + 1;
            if (value.compareAndSet(current, next)) {
                return next;
            }
        }
    }

    public static int updateWith(AtomicInteger value, IntUnaryOperator updater) {
        if (value == null) {
            throw new NullPointerException("value must not be null");
        }
        if (updater == null) {
            throw new NullPointerException("updater must not be null");
        }
        return value.updateAndGet(updater);
    }
}
