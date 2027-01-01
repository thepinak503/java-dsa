package com.dsa.stage05.analysis;

public final class FibonacciCostComparison {

    private static final int MAX_NAIVE_INDEX = 89;

    private FibonacciCostComparison() {
    }

    public static long fibonacciCallCount(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n > MAX_NAIVE_INDEX) {
            throw new IllegalArgumentException("n must be at most " + MAX_NAIVE_INDEX);
        }
        long previous = 0;
        long current = 1;
        for (int i = 1; i <= n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return 2 * current - 1;
    }

    public static int fibIterativeSteps(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n <= 1) {
            return 0;
        }
        return n - 1;
    }
}
