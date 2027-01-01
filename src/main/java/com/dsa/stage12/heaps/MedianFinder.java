package com.dsa.stage12.heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class MedianFinder {

    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    public void addNum(int num) {
        if (lower.isEmpty() || num <= lower.peek()) {
            lower.offer(num);
        } else {
            upper.offer(num);
        }
        if (lower.size() > upper.size() + 1) {
            upper.offer(lower.poll());
        } else if (upper.size() > lower.size()) {
            lower.offer(upper.poll());
        }
    }

    public double findMedian() {
        if (lower.isEmpty()) {
            throw new IllegalStateException("No numbers have been added");
        }
        if (lower.size() > upper.size()) {
            return lower.peek();
        }
        return ((double) lower.peek() + upper.peek()) / 2.0;
    }

    public int size() {
        return lower.size() + upper.size();
    }
}
