package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomisedAlgorithms {
    public static void fisherYatesShuffle(int[] arr, Random rand) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
        }
    }
    public static <T> List<T> reservoirSample(List<T> stream, int k, Random rand) {
        List<T> reservoir = new ArrayList<>(k);
        for (int i = 0; i < stream.size(); i++) {
            T item = stream.get(i);
            if (i < k) reservoir.add(item);
            else {
                int j = rand.nextInt(i + 1);
                if (j < k) reservoir.set(j, item);
            }
        }
        return reservoir;
    }
    public static int randomisedQuickSelect(int[] arr, int k, Random rand) {
        return quickSelect(arr, 0, arr.length - 1, k, rand);
    }
    private static int quickSelect(int[] arr, int left, int right, int k, Random rand) {
        if (left == right) return arr[left];
        int pivotIdx = left + rand.nextInt(right - left + 1);
        int pivot = arr[pivotIdx];
        swap(arr, pivotIdx, right);
        int store = left;
        for (int i = left; i < right; i++) {
            if (arr[i] < pivot) swap(arr, store++, i);
        }
        swap(arr, store, right);
        if (k == store) return arr[k];
        else if (k < store) return quickSelect(arr, left, store - 1, k, rand);
        else return quickSelect(arr, store + 1, right, k, rand);
    }
    public static boolean isProbablePrime(long n, int iterations, Random rand) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        long d = n - 1; int s = 0;
        while ((d & 1) == 0) { d >>= 1; s++; }
        for (int i = 0; i < iterations; i++) {
            long a = 2 + rand.nextLong(n - 3);
            long x = modPow(a, d, n);
            if (x == 1 || x == n - 1) continue;
            boolean composite = true;
            for (int r = 1; r < s; r++) {
                x = modMul(x, x, n);
                if (x == n - 1) { composite = false; break; }
            }
            if (composite) return false;
        }
        return true;
    }
    private static long modMul(long a, long b, long mod) {
        return (a * b) % mod;
    }
    private static long modPow(long a, long e, long mod) {
        long res = 1;
        while (e > 0) {
            if ((e & 1) == 1) res = modMul(res, a, mod);
            a = modMul(a, a, mod);
            e >>= 1;
        }
        return res;
    }
    private static void swap(int[] arr, int i, int j) { int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
}