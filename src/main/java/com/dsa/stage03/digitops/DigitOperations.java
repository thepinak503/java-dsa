package com.dsa.stage03.digitops;

public final class DigitOperations {
    private DigitOperations() {
    }

    public static int[] extractDigits(int number) {
        requireNonNegative(number);
        int count = countDigits(number);
        int[] digits = new int[count];
        int current = number;
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = current % 10;
            current /= 10;
        }
        return digits;
    }

    public static int reverse(int number) {
        requireNonNegative(number);
        long reversed = 0;
        int current = number;
        while (current > 0) {
            reversed = reversed * 10 + current % 10;
            if (reversed > Integer.MAX_VALUE) {
                throw new ArithmeticException("Reversed value overflows int");
            }
            current /= 10;
        }
        return (int) reversed;
    }

    public static int sumDigits(int number) {
        requireNonNegative(number);
        int sum = 0;
        int current = number;
        while (current > 0) {
            sum += current % 10;
            current /= 10;
        }
        return sum;
    }

    public static int countDigits(int number) {
        requireNonNegative(number);
        if (number == 0) {
            return 1;
        }
        int count = 0;
        int current = number;
        while (current > 0) {
            count++;
            current /= 10;
        }
        return count;
    }

    private static void requireNonNegative(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
    }
}
