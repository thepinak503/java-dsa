package com.dsa.stage03.modular;

public final class ModularArithmetic {
    private ModularArithmetic() {
    }

    public static long normalize(long value, long modulus) {
        requirePositiveModulus(modulus);
        return Math.floorMod(value, modulus);
    }

    public static long modAdd(long first, long second, long modulus) {
        requirePositiveModulus(modulus);
        long a = Math.floorMod(first, modulus);
        long b = Math.floorMod(second, modulus);
        if (b >= modulus - a) {
            return a - (modulus - b);
        }
        return a + b;
    }

    public static long modSub(long first, long second, long modulus) {
        requirePositiveModulus(modulus);
        long a = Math.floorMod(first, modulus);
        long b = Math.floorMod(second, modulus);
        if (a >= b) {
            return a - b;
        }
        return modulus - (b - a);
    }

    public static long modMul(long first, long second, long modulus) {
        requirePositiveModulus(modulus);
        long multiplicand = Math.floorMod(first, modulus);
        long multiplier = Math.floorMod(second, modulus);
        long result = 0;
        while (multiplier > 0) {
            if ((multiplier & 1L) == 1L) {
                result = modAdd(result, multiplicand, modulus);
            }
            multiplicand = modAdd(multiplicand, multiplicand, modulus);
            multiplier >>= 1;
        }
        return result;
    }

    public static long modInverse(long value, long modulus) {
        if (modulus <= 1) {
            throw new IllegalArgumentException("Modulus must be greater than 1");
        }
        long oldR = modulus;
        long r = Math.floorMod(value, modulus);
        long oldS = 0;
        long s = 1;
        while (r != 0) {
            long quotient = oldR / r;
            long nextR = oldR - quotient * r;
            oldR = r;
            r = nextR;
            long nextS = oldS - quotient * s;
            oldS = s;
            s = nextS;
        }
        if (oldR != 1) {
            throw new IllegalArgumentException("Inverse does not exist because gcd is not 1");
        }
        return Math.floorMod(oldS, modulus);
    }

    private static void requirePositiveModulus(long modulus) {
        if (modulus <= 0) {
            throw new IllegalArgumentException("Modulus must be positive");
        }
    }
}
