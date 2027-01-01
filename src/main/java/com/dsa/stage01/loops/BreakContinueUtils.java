package com.dsa.stage01.loops;

public class BreakContinueUtils {
    public static int firstDivisorGreaterThan(int number, int threshold) {
        if (number < 2) {
            throw new IllegalArgumentException("number must be at least 2");
        }
        if (threshold < 0) {
            throw new IllegalArgumentException("threshold must not be negative");
        }
        if (threshold >= number) {
            return -1;
        }
        int result = -1;
        for (int divisor = threshold + 1; divisor <= number; divisor++) {
            if (number % divisor == 0) {
                result = divisor;
                break;
            }
        }
        return result;
    }

    public static int firstPrimeAbove(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        int candidate = Math.max(limit + 1, 2);
        while (true) {
            if (isPrime(candidate)) {
                return candidate;
            }
            candidate++;
        }
    }

    public static long sumSkippingMultiples(int limit, int divisor) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        if (divisor < 1) {
            throw new IllegalArgumentException("divisor must be positive");
        }
        long sum = 0;
        for (int number = 1; number <= limit; number++) {
            if (number % divisor == 0) {
                continue;
            }
            sum += number;
        }
        return sum;
    }

    public static int[] firstDuplicatePair(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        int[] pair = new int[0];
        outer:
        for (int first = 0; first < values.length; first++) {
            for (int second = first + 1; second < values.length; second++) {
                if (values[first] == values[second]) {
                    pair = new int[]{first, second};
                    break outer;
                }
            }
        }
        return pair;
    }

    private static boolean isPrime(int value) {
        if (value < 2) {
            return false;
        }
        for (int divisor = 2; (long) divisor * divisor <= value; divisor++) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
