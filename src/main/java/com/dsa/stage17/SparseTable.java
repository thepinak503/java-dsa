package com.dsa.stage17;

import java.util.Arrays;

public class SparseTable {
    private final int[][] stMin;
    private final int[][] stMax;
    private final int[] log2;
    private final int n;
    public SparseTable(int[] arr) {
        n = arr.length;
        int k = (int) (Math.log(n) / Math.log(2)) + 1;
        stMin = new int[n][k];
        stMax = new int[n][k];
        log2 = new int[n + 1];
        log2[1] = 0;
        for (int i = 2; i <= n; i++) log2[i] = log2[i / 2] + 1;
        for (int i = 0; i < n; i++) {
            stMin[i][0] = arr[i];
            stMax[i][0] = arr[i];
        }
        for (int j = 1; (1 << j) <= n; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {
                stMin[i][j] = Math.min(stMin[i][j - 1], stMin[i + (1 << (j - 1))][j - 1]);
                stMax[i][j] = Math.max(stMax[i][j - 1], stMax[i + (1 << (j - 1))][j - 1]);
            }
        }
    }
    public int rangeMin(int L, int R) {
        int j = log2[R - L + 1];
        return Math.min(stMin[L][j], stMin[R - (1 << j) + 1][j]);
    }
    public int rangeMax(int L, int R) {
        int j = log2[R - L + 1];
        return Math.max(stMax[L][j], stMax[R - (1 << j) + 1][j]);
    }
}