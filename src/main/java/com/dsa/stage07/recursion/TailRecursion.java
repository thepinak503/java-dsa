package com.dsa.stage07.recursion;

public class TailRecursion {
    public static int sumTail(int n) {
        return sumTailHelper(n, 0);
    }
    private static int sumTailHelper(int n, int acc) {
        if (n <= 0) return acc;
        return sumTailHelper(n - 1, acc + n);
    }
    public static int sumIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        return sum;
    }
}