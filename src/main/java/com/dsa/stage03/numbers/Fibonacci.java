package com.dsa.stage03.numbers;

import com.dsa.stage03.modular.ModularArithmetic;
import java.util.HashMap;
import java.util.Map;

public final class Fibonacci {
    private Fibonacci() {
    }

    public static long naive(int n) {
        requireNonNegative(n);
        return naiveRecursive(n);
    }

    public static long memoized(int n) {
        requireNonNegative(n);
        Map<Integer, Long> memo = new HashMap<>();
        memo.put(0, 0L);
        memo.put(1, 1L);
        return memoizedRecursive(n, memo);
    }

    public static long iterative(int n) {
        requireNonNegative(n);
        long previous = 0;
        long current = 1;
        for (int i = 0; i < n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return previous;
    }

    public static long fastDoubling(int n) {
        requireNonNegative(n);
        return fastDoublingPair(n)[0];
    }

    public static long fastDoublingMod(int n, long modulus) {
        requireNonNegative(n);
        if (modulus <= 0) {
            throw new IllegalArgumentException("Modulus must be positive");
        }
        if (modulus == 1) {
            return 0;
        }
        return fastDoublingPairMod(n, modulus)[0];
    }

    private static long naiveRecursive(int n) {
        if (n < 2) {
            return n;
        }
        return naiveRecursive(n - 1) + naiveRecursive(n - 2);
    }

    private static long memoizedRecursive(int n, Map<Integer, Long> memo) {
        Long cached = memo.get(n);
        if (cached != null) {
            return cached;
        }
        long value = memoizedRecursive(n - 1, memo) + memoizedRecursive(n - 2, memo);
        memo.put(n, value);
        return value;
    }

    private static long[] fastDoublingPair(int n) {
        if (n == 0) {
            return new long[]{0, 1};
        }
        long[] half = fastDoublingPair(n >> 1);
        long a = half[0];
        long b = half[1];
        long c = a * (2 * b - a);
        long d = a * a + b * b;
        if ((n & 1) == 0) {
            return new long[]{c, d};
        }
        return new long[]{d, c + d};
    }

    private static long[] fastDoublingPairMod(int n, long modulus) {
        if (n == 0) {
            return new long[]{0, 1 % modulus};
        }
        long[] half = fastDoublingPairMod(n >> 1, modulus);
        long a = half[0];
        long b = half[1];
        long twoB = ModularArithmetic.modAdd(b, b, modulus);
        long c = ModularArithmetic.modMul(a, ModularArithmetic.modSub(twoB, a, modulus), modulus);
        long d = ModularArithmetic.modAdd(
                ModularArithmetic.modMul(a, a, modulus),
                ModularArithmetic.modMul(b, b, modulus),
                modulus);
        if ((n & 1) == 0) {
            return new long[]{c, d};
        }
        return new long[]{d, ModularArithmetic.modAdd(c, d, modulus)};
    }

    private static void requireNonNegative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Index must be non-negative");
        }
    }
}
