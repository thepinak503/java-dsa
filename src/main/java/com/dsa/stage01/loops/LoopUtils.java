package com.dsa.stage01.loops;

public class LoopUtils {
    public static long sumTo(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        long sum = 0;
        for (int number = 1; number <= limit; number++) {
            sum += number;
        }
        return sum;
    }

    public static long factorial(int number) {
        if (number < 0 || number > 20) {
            throw new IllegalArgumentException("number must be between 0 and 20");
        }
        long result = 1;
        for (int factor = 2; factor <= number; factor++) {
            result *= factor;
        }
        return result;
    }

    public static String multiplicationTable(int number) {
        if (number < 1) {
            throw new IllegalArgumentException("number must be positive");
        }
        StringBuilder builder = new StringBuilder();
        for (int multiplier = 1; multiplier <= 10; multiplier++) {
            if (multiplier > 1) {
                builder.append("\n");
            }
            builder.append(number)
                    .append(" x ")
                    .append(multiplier)
                    .append(" = ")
                    .append((long) number * multiplier);
        }
        return builder.toString();
    }
}
