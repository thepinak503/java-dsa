package com.dsa.stage03.numbers;

import java.util.ArrayList;
import java.util.List;

public final class ArmstrongNumber {
    private ArmstrongNumber() {
    }

    public static boolean isArmstrong(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        int digits = countDigits(number);
        long sum = 0;
        int remaining = number;
        while (remaining > 0) {
            int digit = remaining % 10;
            sum += power(digit, digits);
            remaining /= 10;
        }
        return sum == number;
    }

    public static List<Integer> armstrongsUpTo(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("Limit must be non-negative");
        }
        List<Integer> result = new ArrayList<>();
        for (int value = 0; value <= limit; value++) {
            if (isArmstrong(value)) {
                result.add(value);
            }
        }
        return result;
    }

    private static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int count = 0;
        int remaining = number;
        while (remaining > 0) {
            count++;
            remaining /= 10;
        }
        return count;
    }

    private static long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
