package com.dsa.stage03.modular;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class FastExponentiationTest {

    @Test
    void powerHandlesKnownValues() {
        assertEquals(1, FastExponentiation.power(2, 0));
        assertEquals(1, FastExponentiation.power(0, 0));
        assertEquals(5, FastExponentiation.power(5, 1));
        assertEquals(1024, FastExponentiation.power(2, 10));
        assertEquals(243, FastExponentiation.power(3, 5));
        assertEquals(-8, FastExponentiation.power(-2, 3));
        assertEquals(16, FastExponentiation.power(-2, 4));
        assertEquals(0, FastExponentiation.power(0, 5));
        assertEquals(1000000000000000000L, FastExponentiation.power(10, 18));
        assertEquals(Long.MAX_VALUE, FastExponentiation.power(Long.MAX_VALUE, 1));
    }

    @Test
    void powerMatchesBruteForceMultiplicationForSmallInputs() {
        for (long base = -10; base <= 10; base++) {
            for (int exponent = 0; exponent <= 8; exponent++) {
                assertEquals(brutePower(base, exponent), FastExponentiation.power(base, exponent));
            }
        }
    }

    @Test
    void powerRejectsNegativeExponentAndOverflow() {
        assertThrows(IllegalArgumentException.class, () -> FastExponentiation.power(2, -1));
        assertThrows(IllegalArgumentException.class, () -> FastExponentiation.power(2, Long.MIN_VALUE));
        assertThrows(ArithmeticException.class, () -> FastExponentiation.power(2, 63));
        assertThrows(ArithmeticException.class, () -> FastExponentiation.power(Long.MAX_VALUE, 2));
    }

    @Test
    void powerModHandlesKnownValues() {
        assertEquals(24, FastExponentiation.powerMod(2, 10, 1000));
        assertEquals(1, FastExponentiation.powerMod(3, 0, 7));
        assertEquals(2, FastExponentiation.powerMod(-2, 3, 5));
        assertEquals(0, FastExponentiation.powerMod(12345, 6789, 1));
        assertEquals(0, FastExponentiation.powerMod(2, 0, 1));
        assertEquals(4, FastExponentiation.powerMod(2, 2, 5));
        assertEquals(1, FastExponentiation.powerMod(2, 1000000006, 1000000007));
    }

    @Test
    void powerModRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> FastExponentiation.powerMod(2, -1, 5));
        assertThrows(IllegalArgumentException.class, () -> FastExponentiation.powerMod(2, 3, 0));
        assertThrows(IllegalArgumentException.class, () -> FastExponentiation.powerMod(2, 3, -7));
    }

    @Test
    void powerModMatchesBigIntegerModPowOnRandomInputs() {
        Random random = new Random(1313L);
        for (int i = 0; i < 300; i++) {
            long base = random.nextLong();
            long exponent = random.nextInt(2000);
            long modulus = Math.floorMod(random.nextLong(), 1000000000000000000L) + 2;
            long expected = BigInteger.valueOf(base)
                    .modPow(BigInteger.valueOf(exponent), BigInteger.valueOf(modulus))
                    .longValueExact();
            assertEquals(expected, FastExponentiation.powerMod(base, exponent, modulus));
        }
    }

    @Test
    void powerModAvoidsOverflowForLargeBaseAndModulus() {
        long modulus = Long.MAX_VALUE;
        long base = Long.MAX_VALUE - 1;
        long expected = BigInteger.valueOf(base).modPow(BigInteger.valueOf(2), BigInteger.valueOf(modulus)).longValueExact();
        assertEquals(expected, FastExponentiation.powerMod(base, 2, modulus));
    }

    private static long brutePower(long base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
