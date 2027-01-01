package com.dsa.stage01.recursion;

public class RecursiveBasics {
    public static long factorial(int number) {
        if (number < 0 || number > 20) {
            throw new IllegalArgumentException("number must be between 0 and 20");
        }
        if (number <= 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static long sumTo(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        if (limit == 0) {
            return 0;
        }
        return limit + sumTo(limit - 1);
    }

    public static long naiveFibonacci(int index) {
        if (index < 0 || index > 92) {
            throw new IllegalArgumentException("index must be between 0 and 92");
        }
        if (index < 2) {
            return index;
        }
        return naiveFibonacci(index - 1) + naiveFibonacci(index - 2);
    }
}
