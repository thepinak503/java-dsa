package com.dsa.stage03.primes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class SieveOfEratosthenesTest {

    @Test
    void sieveHandlesSmallLimits() {
        assertArrayEquals(new boolean[]{false}, SieveOfEratosthenes.sieve(0));
        assertArrayEquals(new boolean[]{false, false}, SieveOfEratosthenes.sieve(1));
        assertArrayEquals(new boolean[]{false, false, true}, SieveOfEratosthenes.sieve(2));
        assertArrayEquals(
                new boolean[]{false, false, true, true, false, true, false, true, false, false, false},
                SieveOfEratosthenes.sieve(10));
    }

    @Test
    void countPrimesHandlesKnownLimits() {
        assertEquals(0, SieveOfEratosthenes.countPrimes(0));
        assertEquals(0, SieveOfEratosthenes.countPrimes(1));
        assertEquals(1, SieveOfEratosthenes.countPrimes(2));
        assertEquals(4, SieveOfEratosthenes.countPrimes(10));
        assertEquals(25, SieveOfEratosthenes.countPrimes(100));
        assertEquals(168, SieveOfEratosthenes.countPrimes(1000));
        assertEquals(1229, SieveOfEratosthenes.countPrimes(10000));
    }

    @Test
    void sieveMatchesTrialDivisionPrimeChecker() {
        Random random = new Random(707L);
        for (int i = 0; i < 100; i++) {
            int limit = random.nextInt(1000);
            boolean[] flags = SieveOfEratosthenes.sieve(limit);
            assertEquals(limit + 1, flags.length);
            List<Integer> fromSieve = new ArrayList<>();
            for (int value = 0; value <= limit; value++) {
                if (flags[value]) {
                    fromSieve.add(value);
                }
            }
            assertEquals(PrimeChecker.primesUpTo(limit), fromSieve);
            assertEquals(fromSieve.size(), SieveOfEratosthenes.countPrimes(limit));
        }
    }

    @Test
    void rejectsNegativeLimits() {
        assertThrows(IllegalArgumentException.class, () -> SieveOfEratosthenes.sieve(-1));
        assertThrows(IllegalArgumentException.class, () -> SieveOfEratosthenes.countPrimes(-5));
    }
}
