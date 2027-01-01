package com.dsa.stage03.primes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class PrimeCheckerTest {

    @Test
    void rejectsNumbersBelowTwo() {
        assertFalse(PrimeChecker.isPrime(-7));
        assertFalse(PrimeChecker.isPrime(0));
        assertFalse(PrimeChecker.isPrime(1));
    }

    @Test
    void recognizesPrimes() {
        assertTrue(PrimeChecker.isPrime(2));
        assertTrue(PrimeChecker.isPrime(3));
        assertTrue(PrimeChecker.isPrime(5));
        assertTrue(PrimeChecker.isPrime(7));
        assertTrue(PrimeChecker.isPrime(11));
        assertTrue(PrimeChecker.isPrime(13));
        assertTrue(PrimeChecker.isPrime(97));
        assertTrue(PrimeChecker.isPrime(7919));
        assertTrue(PrimeChecker.isPrime(Integer.MAX_VALUE));
    }

    @Test
    void rejectsComposites() {
        assertFalse(PrimeChecker.isPrime(4));
        assertFalse(PrimeChecker.isPrime(9));
        assertFalse(PrimeChecker.isPrime(25));
        assertFalse(PrimeChecker.isPrime(49));
        assertFalse(PrimeChecker.isPrime(100));
        assertFalse(PrimeChecker.isPrime(561));
        assertFalse(PrimeChecker.isPrime(7917));
        assertFalse(PrimeChecker.isPrime(2147483646));
    }

    @Test
    void matchesBruteForceDivisorCountOnRandomValues() {
        Random random = new Random(606L);
        for (int i = 0; i < 300; i++) {
            int value = random.nextInt(5000);
            assertEquals(countDivisorPairs(value), PrimeChecker.isPrime(value));
        }
    }

    @Test
    void primesUpToHandlesBoundaries() {
        assertEquals(List.of(), PrimeChecker.primesUpTo(0));
        assertEquals(List.of(), PrimeChecker.primesUpTo(1));
        assertEquals(List.of(2), PrimeChecker.primesUpTo(2));
        assertEquals(List.of(2, 3, 5, 7), PrimeChecker.primesUpTo(10));
        assertEquals(
                List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29),
                PrimeChecker.primesUpTo(30));
    }

    @Test
    void primesUpToRejectsNegativeLimit() {
        assertThrows(IllegalArgumentException.class, () -> PrimeChecker.primesUpTo(-1));
    }

    private static boolean countDivisorPairs(int value) {
        if (value < 2) {
            return false;
        }
        int divisors = 0;
        for (int divisor = 1; divisor <= value; divisor++) {
            if (value % divisor == 0) {
                divisors++;
            }
        }
        return divisors == 2;
    }
}
