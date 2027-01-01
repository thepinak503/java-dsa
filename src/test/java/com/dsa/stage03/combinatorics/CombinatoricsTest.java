package com.dsa.stage03.combinatorics;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class CombinatoricsTest {

    @Test
    void factorialHandlesKnownValues() {
        assertEquals(1L, Combinatorics.factorial(0));
        assertEquals(1L, Combinatorics.factorial(1));
        assertEquals(120L, Combinatorics.factorial(5));
        assertEquals(3628800L, Combinatorics.factorial(10));
        assertEquals(2432902008176640000L, Combinatorics.factorial(20));
    }

    @Test
    void factorialRejectsInvalidInputAndOverflow() {
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.factorial(-1));
        assertThrows(ArithmeticException.class, () -> Combinatorics.factorial(21));
    }

    @Test
    void nPrHandlesKnownValues() {
        assertEquals(1L, Combinatorics.nPr(5, 0));
        assertEquals(120L, Combinatorics.nPr(5, 5));
        assertEquals(20L, Combinatorics.nPr(5, 2));
        assertEquals(720L, Combinatorics.nPr(10, 3));
        assertEquals(1L, Combinatorics.nPr(0, 0));
        assertEquals(311875200L, Combinatorics.nPr(52, 5));
    }

    @Test
    void nPrRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nPr(5, 6));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nPr(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nPr(5, -1));
        assertThrows(ArithmeticException.class, () -> Combinatorics.nPr(100, 20));
    }

    @Test
    void nCrHandlesKnownValues() {
        assertEquals(1L, Combinatorics.nCr(5, 0));
        assertEquals(1L, Combinatorics.nCr(5, 5));
        assertEquals(10L, Combinatorics.nCr(5, 2));
        assertEquals(252L, Combinatorics.nCr(10, 5));
        assertEquals(2598960L, Combinatorics.nCr(52, 5));
        assertEquals(1L, Combinatorics.nCr(0, 0));
        assertEquals(7219428434016265740L, Combinatorics.nCr(66, 33));
    }

    @Test
    void nCrIsSymmetric() {
        for (int n = 0; n <= 30; n++) {
            for (int r = 0; r <= n; r++) {
                assertEquals(Combinatorics.nCr(n, r), Combinatorics.nCr(n, n - r));
            }
        }
    }

    @Test
    void nCrRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCr(5, -1));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCr(-5, 1));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCr(5, 6));
    }

    @Test
    void nCrMatchesBigIntegerBinomialOnRandomInputs() {
        Random random = new Random(1414L);
        for (int i = 0; i < 200; i++) {
            int n = random.nextInt(67);
            int r = random.nextInt(n + 1);
            long expected = binomialBig(n, r).longValueExact();
            assertEquals(expected, Combinatorics.nCr(n, r));
            assertEquals(expected, Combinatorics.nCr(n, n - r));
        }
    }

    @Test
    void nCrModMatchesExactValueModuloPrime() {
        long[] primes = {2, 3, 5, 7, 31, 101, 1009, 1000000007L};
        for (int n = 0; n <= 25; n++) {
            for (int r = 0; r <= n; r++) {
                long exact = Combinatorics.nCr(n, r);
                for (long prime : primes) {
                    if (prime > n) {
                        assertEquals(exact % prime, Combinatorics.nCrMod(n, r, prime));
                    }
                }
            }
        }
        assertEquals(10L, Combinatorics.nCrMod(5, 2, 1000000007L));
        assertEquals(252L, Combinatorics.nCrMod(10, 5, 1000000007L));
        assertEquals(1L, Combinatorics.nCrMod(0, 0, 2));
        assertEquals(1L, Combinatorics.nCrMod(5, 5, 1000000007L));
    }

    @Test
    void nCrModRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCrMod(5, 6, 101));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCrMod(-1, 0, 101));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCrMod(5, 2, -7));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCrMod(5, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCrMod(10, 5, 7));
        assertThrows(IllegalArgumentException.class, () -> Combinatorics.nCrMod(5, 2, 10));
    }

    private static BigInteger binomialBig(int n, int r) {
        BigInteger result = BigInteger.ONE;
        for (int i = 1; i <= r; i++) {
            result = result.multiply(BigInteger.valueOf(n - r + i)).divide(BigInteger.valueOf(i));
        }
        return result;
    }
}
