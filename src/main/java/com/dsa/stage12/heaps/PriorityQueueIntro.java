package com.dsa.stage12.heaps;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class PriorityQueueIntro {

    public PriorityQueue<Integer> newMinHeap() {
        return new PriorityQueue<>();
    }

    public PriorityQueue<Integer> newMaxHeap() {
        return new PriorityQueue<>(Comparator.reverseOrder());
    }

    public List<Integer> drainInOrder(PriorityQueue<Integer> heap, int[] values) {
        if (heap == null) {
            throw new IllegalArgumentException("Heap must not be null");
        }
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        for (int value : values) {
            heap.offer(value);
        }
        List<Integer> ordered = new ArrayList<>();
        while (!heap.isEmpty()) {
            ordered.add(heap.poll());
        }
        return ordered;
    }
}
