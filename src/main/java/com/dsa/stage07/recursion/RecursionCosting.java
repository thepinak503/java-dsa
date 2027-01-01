package com.dsa.stage07.recursion;

public class RecursionCosting {
    public static long fibonacciNaiveCallCount(int n) {
        if (n <= 1) return 1;
        return 1 + fibonacciNaiveCallCount(n - 1) + fibonacciNaiveCallCount(n - 2);
    }
    public static int binarySearchMaxCalls(int n) {
        int calls = 0;
        int low = 0, high = n - 1;
        while (low <= high) {
            calls++;
            low = (low + high) / 2 + 1;
        }
        return calls;
    }
}