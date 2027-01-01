package com.dsa.stage16.fundamentals;

public class FibonacciMemo {
    public static int fib(int n) {
        if (n <= 1) return n;
        int[] memo = new int[n + 1];
        java.util.Arrays.fill(memo, -1);
        return fibMemo(n, memo);
    }
    private static int fibMemo(int n, int[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }
    public static int fibMemoMap(int n) {
        if (n <= 1) return n;
        java.util.Map<Integer, Integer> memo = new java.util.HashMap<>();
        return fibMemoMapHelper(n, memo);
    }
    private static int fibMemoMapHelper(int n, java.util.Map<Integer, Integer> memo) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        int result = fibMemoMapHelper(n - 1, memo) + fibMemoMapHelper(n - 2, memo);
        memo.put(n, result);
        return result;
    }
}