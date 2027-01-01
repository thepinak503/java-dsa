package com.dsa.stage01.loops;

public class WhileLoopUtils {
    public static long reverseDigits(int number) {
        long remaining = number;
        boolean negative = remaining < 0;
        if (negative) {
            remaining = -remaining;
        }
        long reversed = 0;
        do {
            reversed = reversed * 10 + remaining % 10;
            remaining /= 10;
        } while (remaining > 0);
        return negative ? -reversed : reversed;
    }

    public static int countDigits(int number) {
        long remaining = number;
        if (remaining < 0) {
            remaining = -remaining;
        }
        int count = 0;
        do {
            count++;
            remaining /= 10;
        } while (remaining > 0);
        return count;
    }

    public static int collatzSteps(int number) {
        if (number < 1) {
            throw new IllegalArgumentException("number must be at least 1");
        }
        long current = number;
        int steps = 0;
        while (current != 1) {
            if (current % 2 == 0) {
                current /= 2;
            } else {
                current = current * 3 + 1;
            }
            steps++;
        }
        return steps;
    }
}
