package com.dsa.stage03.modular;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class ModularArithmeticTest {

    @Test
    void normalizeHandlesPositiveAndNegativeValues() {
        assertEquals(2, ModularArithmetic.normalize(7, 5));
        assertEquals(3, ModularArithmetic.normalize(-7, 5));
        assertEquals(0, ModularArithmetic.normalize(0, 5));
        assertEquals(0, ModularArithmetic.normalize(5, 5));
        assertEquals(0, ModularArithmetic.normalize(-5, 5));
        assertEquals(6, ModularArithmetic.normalize(Long.MIN_VALUE, 7));
    }

    @Test
    void normalizeRejectsNonPositiveModulus() {
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.normalize(5, 0));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.normalize(5, -3));
    }

    @Test
    void modAddHandlesKnownValues() {
        assertEquals(2, ModularArithmetic.modAdd(3, 4, 5));
        assertEquals(1, ModularArithmetic.modAdd(-3, 4, 5));
        assertEquals(0, ModularArithmetic.modAdd(0, 0, 1));
        assertEquals(0, ModularArithmetic.modAdd(Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE));
        assertEquals(0, ModularArithmetic.modAdd(1, -1, 7));
    }

    @Test
    void modSubHandlesKnownValues() {
        assertEquals(4, ModularArithmetic.modSub(3, 4, 5));
        assertEquals(2, ModularArithmetic.modSub(-1, -3, 5));
        assertEquals(0, ModularArithmetic.modSub(0, 0, 5));
        assertEquals(0, ModularArithmetic.modSub(7, 7, 1));
        assertEquals(0, ModularArithmetic.modSub(0, 0, Long.MAX_VALUE));
    }

    @Test
    void modMulHandlesKnownValues() {
        assertEquals(2, ModularArithmetic.modMul(3, 4, 5));
        assertEquals(3, ModularArithmetic.modMul(-3, 4, 5));
        assertEquals(0, ModularArithmetic.modMul(0, 12345, 7));
        assertEquals(0, ModularArithmetic.modMul(12345, 0, 1));
        assertEquals(6, ModularArithmetic.modMul(7, 8, 10));
        assertEquals(1, ModularArithmetic.modMul(-1, -1, 5));
    }

    @Test
    void modMulAvoidsOverflowForLargeValues() {
        long modulus = Long.MAX_VALUE;
        long first = Long.MAX_VALUE - 1;
        long second = Long.MAX_VALUE - 1;
        long expected = BigInteger.valueOf(first)
                .multiply(BigInteger.valueOf(second))
                .mod(BigInteger.valueOf(modulus))
                .longValueExact();
        assertEquals(expected, ModularArithmetic.modMul(first, second, modulus));
    }

    @Test
    void operationsMatchBigIntegerOnRandomInputs() {
        Random random = new Random(1111L);
        long[] moduli = {2, 3, 7, 97, 1000000007L, 999999999999999989L};
        for (int i = 0; i < 200; i++) {
            long first = random.nextLong();
            long second = random.nextLong();
            long modulus = moduli[random.nextInt(moduli.length)];
            BigInteger bigFirst = BigInteger.valueOf(first);
            BigInteger bigSecond = BigInteger.valueOf(second);
            BigInteger bigModulus = BigInteger.valueOf(modulus);
            assertEquals(bigFirst.mod(bigModulus).longValueExact(), ModularArithmetic.normalize(first, modulus));
            assertEquals(
                    bigFirst.add(bigSecond).mod(bigModulus).longValueExact(),
                    ModularArithmetic.modAdd(first, second, modulus));
            assertEquals(
                    bigFirst.subtract(bigSecond).mod(bigModulus).longValueExact(),
                    ModularArithmetic.modSub(first, second, modulus));
            assertEquals(
                    bigFirst.multiply(bigSecond).mod(bigModulus).longValueExact(),
                    ModularArithmetic.modMul(first, second, modulus));
        }
    }

    @Test
    void modInverseHandlesKnownValues() {
        assertEquals(4, ModularArithmetic.modInverse(3, 11));
        assertEquals(12, ModularArithmetic.modInverse(10, 17));
        assertEquals(1, ModularArithmetic.modInverse(1, 5));
        assertEquals(7, ModularArithmetic.modInverse(-3, 11));
        assertEquals(2, ModularArithmetic.modInverse(2, 3));
    }

    @Test
    void modInverseRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(2, 4));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(6, 9));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(0, 5));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(1, 1));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(1, 0));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(3, -7));
    }

    @Test
    void modInverseMatchesBigIntegerForCoprimePairs() {
        Random random = new Random(1212L);
        for (int i = 0; i < 200; i++) {
            long modulus = random.nextInt(1000000) + 2;
            long value = random.nextInt(1000000) - 500000;
            if (GcdLcmHelper.gcd(value, modulus) == 1) {
                long inverse = ModularArithmetic.modInverse(value, modulus);
                assertEquals(
                        BigInteger.valueOf(value).mod(BigInteger.valueOf(modulus))
                                .modInverse(BigInteger.valueOf(modulus)).longValueExact(),
                        inverse);
                assertEquals(1, ModularArithmetic.modMul(value, inverse, modulus));
            } else {
                assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modInverse(value, modulus));
            }
        }
    }

    @Test
    void rejectsNonPositiveModulusForArithmeticOperations() {
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modAdd(1, 2, 0));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modSub(1, 2, 0));
        assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.modMul(1, 2, -5));
    }

    private static final class GcdLcmHelper {
        private GcdLcmHelper() {
        }

        static long gcd(long first, long second) {
            long a = Math.abs(first);
            long b = Math.abs(second);
            while (b != 0) {
                long remainder = a % b;
                a = b;
                b = remainder;
            }
            return a;
        }
    }
}
