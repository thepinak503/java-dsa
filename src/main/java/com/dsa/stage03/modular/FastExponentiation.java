package com.dsa.stage03.modular;

public final class FastExponentiation {
    private FastExponentiation() {
    }

    public static long power(long base, long exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        long result = 1;
        long factor = base;
        long remaining = exponent;
        while (remaining > 0) {
            if ((remaining & 1L) == 1L) {
                result = Math.multiplyExact(result, factor);
            }
            remaining >>= 1;
            if (remaining > 0) {
                factor = Math.multiplyExact(factor, factor);
            }
        }
        return result;
    }

    public static long powerMod(long base, long exponent, long modulus) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        if (modulus <= 0) {
            throw new IllegalArgumentException("Modulus must be positive");
        }
        if (modulus == 1) {
            return 0;
        }
        long result = 1;
        long factor = Math.floorMod(base, modulus);
        long remaining = exponent;
        while (remaining > 0) {
            if ((remaining & 1L) == 1L) {
                result = ModularArithmetic.modMul(result, factor, modulus);
            }
            remaining >>= 1;
            if (remaining > 0) {
                factor = ModularArithmetic.modMul(factor, factor, modulus);
            }
        }
        return result;
    }
}
