package com.dsa.stage03.primes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class PrimeFactorizationTest {

    @Test
    void factorizeHandlesKnownValues() {
        assertEquals(List.of(), PrimeFactorization.factorize(1));
        assertEquals(List.of(2), PrimeFactorization.factorize(2));
        assertEquals(List.of(2, 2, 3), PrimeFactorization.factorize(12));
        assertEquals(List.of(2, 2, 5, 5), PrimeFactorization.factorize(100));
        assertEquals(List.of(97), PrimeFactorization.factorize(97));
        assertEquals(List.of(2, 2, 2, 3, 3, 5), PrimeFactorization.factorize(360));
        assertEquals(List.of(7919), PrimeFactorization.factorize(7919));
    }

    @Test
    void factorizeIncludesMultiplicityForPowersOfTwo() {
        List<Integer> factors = PrimeFactorization.factorize(1024);
        assertEquals(10, factors.size());
        for (int factor : factors) {
            assertEquals(2, factor);
        }
    }

    @Test
    void factorizeRejectsZeroAndNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> PrimeFactorization.factorize(0));
        assertThrows(IllegalArgumentException.class, () -> PrimeFactorization.factorize(-12));
        assertThrows(IllegalArgumentException.class, () -> PrimeFactorization.factorize(Integer.MIN_VALUE));
    }

    @Test
    void smallestPrimeFactorHandlesKnownValues() {
        assertEquals(2, PrimeFactorization.smallestPrimeFactor(2));
        assertEquals(3, PrimeFactorization.smallestPrimeFactor(3));
        assertEquals(2, PrimeFactorization.smallestPrimeFactor(4));
        assertEquals(3, PrimeFactorization.smallestPrimeFactor(9));
        assertEquals(3, PrimeFactorization.smallestPrimeFactor(15));
        assertEquals(5, PrimeFactorization.smallestPrimeFactor(25));
        assertEquals(7, PrimeFactorization.smallestPrimeFactor(49));
        assertEquals(97, PrimeFactorization.smallestPrimeFactor(97));
        assertEquals(7919, PrimeFactorization.smallestPrimeFactor(7919));
    }

    @Test
    void smallestPrimeFactorRejectsValuesBelowTwo() {
        assertThrows(IllegalArgumentException.class, () -> PrimeFactorization.smallestPrimeFactor(0));
        assertThrows(IllegalArgumentException.class, () -> PrimeFactorization.smallestPrimeFactor(1));
        assertThrows(IllegalArgumentException.class, () -> PrimeFactorization.smallestPrimeFactor(-5));
    }

    @Test
    void factorizeProducesSortedPrimesWithCorrectProduct() {
        Random random = new Random(1010L);
        for (int i = 0; i < 200; i++) {
            int number = random.nextInt(100000) + 2;
            List<Integer> factors = PrimeFactorization.factorize(number);
            long product = 1;
            int previous = 0;
            for (int factor : factors) {
                assertTrue(PrimeChecker.isPrime(factor));
                assertTrue(factor >= previous);
                previous = factor;
                product *= factor;
            }
            assertEquals(number, product);
            assertEquals(factors.get(0), PrimeFactorization.smallestPrimeFactor(number));
        }
    }

    @Test
    void factorizeMatchesTrialDivisionReference() {
        for (int number = 2; number <= 300; number++) {
            List<Integer> expected = new ArrayList<>();
            int remaining = number;
            for (int divisor = 2; divisor <= remaining; divisor++) {
                while (remaining % divisor == 0) {
                    expected.add(divisor);
                    remaining /= divisor;
                }
            }
            assertEquals(expected, PrimeFactorization.factorize(number));
        }
    }
}
