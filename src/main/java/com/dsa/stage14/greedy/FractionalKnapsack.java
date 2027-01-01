package com.dsa.stage14.greedy;

import java.util.Arrays;

public class FractionalKnapsack {

    public double maxValue(int[] weights, int[] values, int capacity) {
        validate(weights, values, capacity);
        int n = weights.length;
        if (n == 0 || capacity == 0) {
            return 0.0;
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            long left = (long) values[a] * weights[b];
            long right = (long) values[b] * weights[a];
            return Long.compare(right, left);
        });
        long remainingCapacity = capacity;
        double totalValue = 0.0;
        for (int index : order) {
            if (remainingCapacity == 0L) {
                break;
            }
            long taken = Math.min(remainingCapacity, (long) weights[index]);
            totalValue += (double) taken * values[index] / weights[index];
            remainingCapacity -= taken;
        }
        return totalValue;
    }

    private void validate(int[] weights, int[] values, int capacity) {
        if (weights == null || values == null) {
            throw new IllegalArgumentException("Weights and values must not be null");
        }
        if (weights.length != values.length) {
            throw new IllegalArgumentException("Weights and values must have the same length");
        }
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must not be negative");
        }
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] <= 0) {
                throw new IllegalArgumentException("Each weight must be positive");
            }
            if (values[i] < 0) {
                throw new IllegalArgumentException("Each value must not be negative");
            }
        }
    }
}
