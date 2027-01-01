package com.dsa.stage01.operators;

public class LogicalOps {
    public static boolean evaluateAnd(boolean left, int[] rightEvaluations) {
        validateCounter(rightEvaluations);
        return left && incrementAndReturnTrue(rightEvaluations);
    }

    public static boolean evaluateOr(boolean left, int[] rightEvaluations) {
        validateCounter(rightEvaluations);
        return left || incrementAndReturnFalse(rightEvaluations);
    }

    public static int[] prefixIncrement(int value) {
        int result = ++value;
        return new int[]{result, value};
    }

    public static int[] postfixIncrement(int value) {
        int result = value++;
        return new int[]{result, value};
    }

    public static int[] prefixDecrement(int value) {
        int result = --value;
        return new int[]{result, value};
    }

    public static int[] postfixDecrement(int value) {
        int result = value--;
        return new int[]{result, value};
    }

    public static int addAssign(int current, int delta) {
        current += delta;
        return current;
    }

    public static int subtractAssign(int current, int delta) {
        current -= delta;
        return current;
    }

    public static int multiplyAssign(int current, int factor) {
        current *= factor;
        return current;
    }

    public static int divideAssign(int current, int divisor) {
        requireNonZero(divisor);
        current /= divisor;
        return current;
    }

    public static int remainderAssign(int current, int divisor) {
        requireNonZero(divisor);
        current %= divisor;
        return current;
    }

    public static boolean logicalNot(boolean value) {
        return !value;
    }

    public static int negate(int value) {
        return -value;
    }

    private static boolean incrementAndReturnTrue(int[] counter) {
        counter[0]++;
        return true;
    }

    private static boolean incrementAndReturnFalse(int[] counter) {
        counter[0]++;
        return false;
    }

    private static void validateCounter(int[] counter) {
        if (counter == null || counter.length == 0) {
            throw new IllegalArgumentException("counter must have at least one element");
        }
    }

    private static void requireNonZero(int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("divisor must not be zero");
        }
    }
}
