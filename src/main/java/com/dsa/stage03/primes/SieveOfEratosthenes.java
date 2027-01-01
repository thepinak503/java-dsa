package com.dsa.stage03.primes;

public final class SieveOfEratosthenes {
    private SieveOfEratosthenes() {
    }

    public static boolean[] sieve(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("Limit must be non-negative");
        }
        boolean[] isPrime = new boolean[limit + 1];
        for (int i = 2; i <= limit; i++) {
            isPrime[i] = true;
        }
        for (int candidate = 2; candidate <= limit / candidate; candidate++) {
            if (isPrime[candidate]) {
                for (int multiple = candidate * candidate; multiple <= limit; multiple += candidate) {
                    isPrime[multiple] = false;
                }
            }
        }
        return isPrime;
    }

    public static int countPrimes(int limit) {
        boolean[] isPrime = sieve(limit);
        int count = 0;
        for (int i = 2; i < isPrime.length; i++) {
            if (isPrime[i]) {
                count++;
            }
        }
        return count;
    }
}
