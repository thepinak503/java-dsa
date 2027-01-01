package com.dsa.stage12.heaps;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class KthElement {

    public int kthLargest(int[] values, int k) {
        validate(values, k);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int value : values) {
            minHeap.offer(value);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public int kthSmallest(int[] values, int k) {
        validate(values, k);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int value : values) {
            maxHeap.offer(value);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        return maxHeap.peek();
    }

    public int kthLargestBySorting(int[] values, int k) {
        validate(values, k);
        int[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        return copy[values.length - k];
    }

    public int kthSmallestBySorting(int[] values, int k) {
        validate(values, k);
        int[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        return copy[k - 1];
    }

    private void validate(int[] values, int k) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("k must be between 1 and array length");
        }
    }
}
