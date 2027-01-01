package com.dsa.stage05.analysis;

public final class OperationCounter {

    private OperationCounter() {
    }

    public static int countLinearSearchSteps(int[] values, int target) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        int steps = 0;
        for (int value : values) {
            steps++;
            if (value == target) {
                return steps;
            }
        }
        return steps;
    }

    public static int countBinarySearchSteps(int[] sorted, int target) {
        if (sorted == null) {
            throw new IllegalArgumentException("sorted must not be null");
        }
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i - 1] > sorted[i]) {
                throw new IllegalArgumentException("sorted must be in non-decreasing order");
            }
        }
        int low = 0;
        int high = sorted.length - 1;
        int steps = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            steps++;
            if (sorted[mid] == target) {
                return steps;
            }
            if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return steps;
    }

    public static int countLoopSteps(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        int steps = 0;
        for (int i = 0; i < n; i++) {
            steps++;
        }
        return steps;
    }
}
