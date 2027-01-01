package com.dsa.stage03.divisors;

import java.util.ArrayList;
import java.util.List;

public final class Divisors {
    private Divisors() {
    }

    public static List<Integer> listDivisors(int number) {
        requirePositive(number);
        List<Integer> small = new ArrayList<>();
        List<Integer> large = new ArrayList<>();
        for (int divisor = 1; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                small.add(divisor);
                int paired = number / divisor;
                if (paired != divisor) {
                    large.add(paired);
                }
            }
        }
        for (int i = large.size() - 1; i >= 0; i--) {
            small.add(large.get(i));
        }
        return small;
    }

    public static int countDivisors(int number) {
        requirePositive(number);
        int count = 0;
        for (int divisor = 1; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                count++;
                if (divisor != number / divisor) {
                    count++;
                }
            }
        }
        return count;
    }

    public static long sumDivisors(int number) {
        requirePositive(number);
        long sum = 0;
        for (int divisor = 1; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                sum += divisor;
                int paired = number / divisor;
                if (paired != divisor) {
                    sum += paired;
                }
            }
        }
        return sum;
    }

    private static void requirePositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
    }
}
