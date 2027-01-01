package com.dsa.stage02.iterableiterator;

import java.util.Iterator;

public class NumberRange implements Iterable<Integer> {
    private final int start;
    private final int end;
    private final int step;

    public NumberRange(int start, int end) {
        this(start, end, 1);
    }

    public NumberRange(int start, int end, int step) {
        if (step <= 0) {
            throw new IllegalArgumentException("Step must be positive");
        }
        this.start = start;
        this.end = end;
        this.step = step;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    public int getStep() {
        return step;
    }

    public int size() {
        if (start > end) {
            return 0;
        }
        return (int) (((long) end - start) / step + 1);
    }

    @Override
    public Iterator<Integer> iterator() {
        return new RangeIterator(start, end, step);
    }
}
