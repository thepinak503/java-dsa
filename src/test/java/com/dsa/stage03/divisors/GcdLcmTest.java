package com.dsa.stage03.divisors;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class GcdLcmTest {

    @Test
    void gcdHandlesEdgeCases() {
        assertEquals(0, GcdLcm.gcdIterative(0, 0));
        assertEquals(0, GcdLcm.gcdRecursive(0, 0));
        assertEquals(5, GcdLcm.gcdIterative(0, 5));
        assertEquals(5, GcdLcm.gcdIterative(5, 0));
        assertEquals(5, GcdLcm.gcdRecursive(0, 5));
        assertEquals(5, GcdLcm.gcdRecursive(5, 0));
        assertEquals(1, GcdLcm.gcdIterative(1, 1));
        assertEquals(1, GcdLcm.gcdRecursive(1, 1));
    }

    @Test
    void gcdHandlesKnownValuesIncludingNegatives() {
        assertEquals(6, GcdLcm.gcdIterative(12, 18));
        assertEquals(6, GcdLcm.gcdRecursive(12, 18));
        assertEquals(6, GcdLcm.gcdIterative(48, 18));
        assertEquals(6, GcdLcm.gcdRecursive(48, 18));
        assertEquals(1, GcdLcm.gcdIterative(17, 13));
        assertEquals(1, GcdLcm.gcdRecursive(17, 13));
        assertEquals(6, GcdLcm.gcdIterative(-12, 18));
        assertEquals(6, GcdLcm.gcdRecursive(-12, -18));
        assertEquals(6, GcdLcm.gcdIterative(12, -18));
    }

    @Test
    void gcdRejectsLongMinValue() {
        assertThrows(IllegalArgumentException.class, () -> GcdLcm.gcdIterative(Long.MIN_VALUE, 2));
        assertThrows(IllegalArgumentException.class, () -> GcdLcm.gcdRecursive(2, Long.MIN_VALUE));
        assertThrows(IllegalArgumentException.class, () -> GcdLcm.lcm(Long.MIN_VALUE, 2));
    }

    @Test
    void gcdIterativeRecursiveAndBruteForceAgree() {
        Random random = new Random(808L);
        for (int i = 0; i < 300; i++) {
            long first = random.nextInt(2000) - 1000;
            long second = random.nextInt(2000) - 1000;
            long iterative = GcdLcm.gcdIterative(first, second);
            long recursive = GcdLcm.gcdRecursive(first, second);
            assertEquals(iterative, recursive);
            assertEquals(bruteGcd(Math.abs(first), Math.abs(second)), iterative);
        }
    }

    @Test
    void lcmHandlesKnownValues() {
        assertEquals(0, GcdLcm.lcm(0, 5));
        assertEquals(0, GcdLcm.lcm(5, 0));
        assertEquals(0, GcdLcm.lcm(0, 0));
        assertEquals(12, GcdLcm.lcm(4, 6));
        assertEquals(42, GcdLcm.lcm(21, 6));
        assertEquals(12, GcdLcm.lcm(-4, 6));
        assertEquals(12, GcdLcm.lcm(-4, -6));
        assertEquals(7, GcdLcm.lcm(1, 7));
        assertEquals(9223372036854775806L, GcdLcm.lcm(4611686018427387903L, 2));
    }

    @Test
    void lcmThrowsOnOverflow() {
        assertThrows(ArithmeticException.class, () -> GcdLcm.lcm(Long.MAX_VALUE, Long.MAX_VALUE - 1));
    }

    @Test
    void lcmMatchesBigIntegerFormulaOnRandomValues() {
        Random random = new Random(909L);
        for (int i = 0; i < 300; i++) {
            long first = random.nextInt(100000) + 1;
            long second = random.nextInt(100000) + 1;
            long expected = BigInteger.valueOf(first)
                    .divide(BigInteger.valueOf(GcdLcm.gcdIterative(first, second)))
                    .multiply(BigInteger.valueOf(second))
                    .longValueExact();
            assertEquals(expected, GcdLcm.lcm(first, second));
        }
    }

    private static long bruteGcd(long first, long second) {
        if (first == 0 && second == 0) {
            return 0;
        }
        long limit = Math.min(first == 0 ? second : first, second == 0 ? first : second);
        long best = 1;
        for (long candidate = 1; candidate <= limit; candidate++) {
            if (first % candidate == 0 && second % candidate == 0) {
                best = candidate;
            }
        }
        return best;
    }
}
