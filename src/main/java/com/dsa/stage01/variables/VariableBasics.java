package com.dsa.stage01.variables;

public class VariableBasics {
    public static final double TAX_RATE = 0.18;
    public static final int MAX_ATTEMPTS = 3;

    public static int[] swap(int first, int second) {
        int temp = first;
        int swappedFirst = second;
        int swappedSecond = temp;
        return new int[]{swappedFirst, swappedSecond};
    }

    public static void swapInPlace(int[] values, int firstIndex, int secondIndex) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        if (firstIndex < 0 || firstIndex >= values.length || secondIndex < 0 || secondIndex >= values.length) {
            throw new IllegalArgumentException("index out of bounds");
        }
        int temp = values[firstIndex];
        values[firstIndex] = values[secondIndex];
        values[secondIndex] = temp;
    }

    public static double totalWithTax(double subtotal) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("subtotal must not be negative");
        }
        return subtotal + subtotal * TAX_RATE;
    }

    public static boolean canAttempt(int attemptsUsed) {
        if (attemptsUsed < 0) {
            throw new IllegalArgumentException("attemptsUsed must not be negative");
        }
        return attemptsUsed < MAX_ATTEMPTS;
    }
}
