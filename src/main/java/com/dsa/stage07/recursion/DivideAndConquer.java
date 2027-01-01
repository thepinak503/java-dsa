package com.dsa.stage07.recursion;

public class DivideAndConquer {
    public static int maxOfArray(int[] arr) {
        return maxHelper(arr, 0, arr.length - 1);
    }
    private static int maxHelper(int[] arr, int low, int high) {
        if (low == high) return arr[low];
        int mid = low + (high - low) / 2;
        return Math.max(maxHelper(arr, low, mid), maxHelper(arr, mid + 1, high));
    }
    public static long fastPower(long base, long exp) {
        if (exp == 0) return 1;
        long half = fastPower(base, exp / 2);
        return exp % 2 == 0 ? half * half : half * half * base;
    }
    public static int sumOfArray(int[] arr) {
        return sumHelper(arr, 0, arr.length - 1);
    }
    private static int sumHelper(int[] arr, int low, int high) {
        if (low > high) return 0;
        if (low == high) return arr[low];
        int mid = low + (high - low) / 2;
        return sumHelper(arr, low, mid) + sumHelper(arr, mid + 1, high);
    }
}