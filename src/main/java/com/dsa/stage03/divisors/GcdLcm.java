package com.dsa.stage03.divisors;

public final class GcdLcm {
    private GcdLcm() {
    }

    public static long gcdIterative(long first, long second) {
        long a = absolute(first);
        long b = absolute(second);
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static long gcdRecursive(long first, long second) {
        long a = absolute(first);
        long b = absolute(second);
        return gcdRecursiveNonNegative(a, b);
    }

    public static long lcm(long first, long second) {
        long a = absolute(first);
        long b = absolute(second);
        if (a == 0 || b == 0) {
            return 0;
        }
        long divisor = gcdIterative(a, b);
        return Math.multiplyExact(a / divisor, b);
    }

    private static long gcdRecursiveNonNegative(long a, long b) {
        if (b == 0) {
            return a;
        }
        return gcdRecursiveNonNegative(b, a % b);
    }

    private static long absolute(long value) {
        if (value == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Value is too small to convert to a positive long");
        }
        return value < 0 ? -value : value;
    }
}
