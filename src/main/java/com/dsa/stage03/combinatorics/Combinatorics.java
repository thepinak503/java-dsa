package com.dsa.stage03.combinatorics;

import com.dsa.stage03.divisors.GcdLcm;
import com.dsa.stage03.modular.FastExponentiation;
import com.dsa.stage03.modular.ModularArithmetic;

public final class Combinatorics {
    private Combinatorics() {
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        long result = 1;
        for (int value = 2; value <= n; value++) {
            result = Math.multiplyExact(result, value);
        }
        return result;
    }

    public static long nPr(int n, int r) {
        validateNandR(n, r);
        long result = 1;
        for (int i = 0; i < r; i++) {
            result = Math.multiplyExact(result, n - i);
        }
        return result;
    }

    public static long nCr(int n, int r) {
        validateNandR(n, r);
        int effectiveR = Math.min(r, n - r);
        long result = 1;
        for (int i = 1; i <= effectiveR; i++) {
            long numerator = n - effectiveR + i;
            long common = GcdLcm.gcdIterative(numerator, i);
            numerator /= common;
            long denominator = i / common;
            result = Math.multiplyExact(result / denominator, numerator);
        }
        return result;
    }

    public static long nCrMod(int n, int r, long modulus) {
        validateNandR(n, r);
        if (modulus <= 1) {
            throw new IllegalArgumentException("Modulus must be greater than 1");
        }
        if (modulus <= n) {
            throw new IllegalArgumentException("Modulus must be a prime strictly greater than n");
        }
        if (!isPrimeLong(modulus)) {
            throw new IllegalArgumentException("Modulus must be prime");
        }
        int effectiveR = Math.min(r, n - r);
        if (effectiveR == 0) {
            return 1;
        }
        long numerator = 1;
        long denominator = 1;
        for (int i = 1; i <= effectiveR; i++) {
            numerator = ModularArithmetic.modMul(numerator, n - effectiveR + i, modulus);
            denominator = ModularArithmetic.modMul(denominator, i, modulus);
        }
        long inverseDenominator = FastExponentiation.powerMod(denominator, modulus - 2, modulus);
        return ModularArithmetic.modMul(numerator, inverseDenominator, modulus);
    }

    private static void validateNandR(int n, int r) {
        if (n < 0 || r < 0 || r > n) {
            throw new IllegalArgumentException("Require 0 <= r <= n");
        }
    }

    private static boolean isPrimeLong(long value) {
        if (value < 2) {
            return false;
        }
        if (value == 2) {
            return true;
        }
        if (value % 2 == 0) {
            return false;
        }
        for (long divisor = 3; divisor <= value / divisor; divisor += 2) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
