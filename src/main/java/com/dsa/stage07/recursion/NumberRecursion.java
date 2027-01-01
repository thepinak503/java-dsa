package com.dsa.stage07.recursion;

public class NumberRecursion {
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    public static int sumTo(int n) {
        if (n <= 0) return 0;
        return n + sumTo(n - 1);
    }
    public static int power(int base, int exp) {
        if (exp <= 0) return 1;
        return base * power(base, exp - 1);
    }
    public static int digitSum(int n) {
        if (n < 10) return n;
        return n % 10 + digitSum(n / 10);
    }
}