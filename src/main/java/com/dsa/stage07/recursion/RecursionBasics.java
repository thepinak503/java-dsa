package com.dsa.stage07.recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RecursionBasics {
    public static List<Integer> countDown(int n) {
        if (n <= 0) return Collections.emptyList();
        List<Integer> result = new ArrayList<>();
        for (int i = n; i >= 1; i--) result.add(i);
        return result;
    }
    public static int sumTo(int n) {
        if (n <= 0) return 0;
        return n + sumTo(n - 1);
    }
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    public static int factorialIterative(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }
}