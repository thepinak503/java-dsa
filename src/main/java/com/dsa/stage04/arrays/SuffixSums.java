package com.dsa.stage04.arrays;

public class SuffixSums {

    public long[] build(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int n = arr.length;
        long[] suffix = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }
        return suffix;
    }

    public int[] suffixMax(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int n = arr.length;
        int[] result = new int[n];
        if (n == 0) {
            return result;
        }
        result[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            result[i] = Math.max(arr[i], result[i + 1]);
        }
        return result;
    }
}
