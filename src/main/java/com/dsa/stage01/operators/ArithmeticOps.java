package com.dsa.stage01.operators;

public class ArithmeticOps {
    public static int intDivision(int dividend, int divisor) {
        requireNonZero(divisor);
        return dividend / divisor;
    }

    public static double doubleDivision(int dividend, int divisor) {
        requireNonZero(divisor);
        return (double) dividend / divisor;
    }

    public static int remainder(int dividend, int divisor) {
        requireNonZero(divisor);
        return dividend % divisor;
    }

    public static boolean isDivisible(int dividend, int divisor) {
        requireNonZero(divisor);
        return dividend % divisor == 0;
    }

    public static boolean isEqual(int first, int second) {
        return first == second;
    }

    public static boolean isGreater(int first, int second) {
        return first > second;
    }

    public static boolean isLessOrEqual(int first, int second) {
        return first <= second;
    }

    public static boolean isBetweenInclusive(int value, int low, int high) {
        if (low > high) {
            throw new IllegalArgumentException("low must not exceed high");
        }
        return value >= low && value <= high;
    }

    private static void requireNonZero(int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("divisor must not be zero");
        }
    }
}
