package com.dsa.stage03.primes;

import java.util.ArrayList;
import java.util.List;

public final class PrimeFactorization {
    private PrimeFactorization() {
    }

    public static List<Integer> factorize(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
        List<Integer> factors = new ArrayList<>();
        int remaining = number;
        while (remaining % 2 == 0) {
            factors.add(2);
            remaining /= 2;
        }
        for (int divisor = 3; divisor <= remaining / divisor; divisor += 2) {
            while (remaining % divisor == 0) {
                factors.add(divisor);
                remaining /= divisor;
            }
        }
        if (remaining > 1) {
            factors.add(remaining);
        }
        return factors;
    }

    public static int smallestPrimeFactor(int number) {
        if (number < 2) {
            throw new IllegalArgumentException("Number must be at least 2");
        }
        if (number % 2 == 0) {
            return 2;
        }
        for (int divisor = 3; divisor <= number / divisor; divisor += 2) {
            if (number % divisor == 0) {
                return divisor;
            }
        }
        return number;
    }
}
