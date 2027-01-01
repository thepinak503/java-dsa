package com.dsa.stage05.analysis;

public final class GrowthRates {

    private static final int MAX_EXPONENTIAL_INDEX = 62;

    private GrowthRates() {
    }

    public static long constantSteps(int n) {
        requireNonNegative(n);
        return 1;
    }

    public static long logarithmicSteps(int n) {
        requireNonNegative(n);
        int steps = 0;
        int value = n;
        while (value > 1) {
            value = value / 2;
            steps++;
        }
        return steps;
    }

    public static long linearSteps(int n) {
        requireNonNegative(n);
        return n;
    }

    public static long linearithmicSteps(int n) {
        requireNonNegative(n);
        return n * logarithmicSteps(n);
    }

    public static long quadraticSteps(int n) {
        requireNonNegative(n);
        return (long) n * n;
    }

    public static long exponentialSteps(int n) {
        requireNonNegative(n);
        if (n > MAX_EXPONENTIAL_INDEX) {
            throw new IllegalArgumentException("n must be at most " + MAX_EXPONENTIAL_INDEX);
        }
        return 1L << n;
    }

    private static void requireNonNegative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
    }
}
