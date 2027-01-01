package com.dsa.stage17;

import java.util.Arrays;

public class SqrtDecomposition {
    private final int n;
    private final int blockSize;
    private final int[] arr;
    private final int[] blockSum;
    private final int[] blockMin;
    public SqrtDecomposition(int[] arr) {
        this.arr = arr.clone();
        n = arr.length;
        blockSize = (int) Math.sqrt(n) + 1;
        int blocks = (n + blockSize - 1) / blockSize;
        blockSum = new int[blocks];
        blockMin = new int[blocks];
        Arrays.fill(blockMin, Integer.MAX_VALUE);
        for (int i = 0; i < n; i++) {
            int b = i / blockSize;
            blockSum[b] += arr[i];
            blockMin[b] = Math.min(blockMin[b], arr[i]);
        }
    }
    public int rangeSum(int L, int R) {
        int sum = 0;
        int startBlock = L / blockSize;
        int endBlock = R / blockSize;
        if (startBlock == endBlock) {
            for (int i = L; i <= R; i++) sum += arr[i];
        } else {
            for (int i = L; i < (startBlock + 1) * blockSize; i++) sum += arr[i];
            for (int b = startBlock + 1; b < endBlock; b++) sum += blockSum[b];
            for (int i = endBlock * blockSize; i <= R; i++) sum += arr[i];
        }
        return sum;
    }
    public void pointUpdate(int idx, int val) {
        int b = idx / blockSize;
        blockSum[b] += val - arr[idx];
        arr[idx] = val;
        blockMin[b] = Integer.MAX_VALUE;
        for (int i = b * blockSize; i < Math.min(n, (b + 1) * blockSize); i++) {
            blockMin[b] = Math.min(blockMin[b], arr[i]);
        }
    }
    public int rangeMin(int L, int R) {
        int min = Integer.MAX_VALUE;
        int startBlock = L / blockSize;
        int endBlock = R / blockSize;
        if (startBlock == endBlock) {
            for (int i = L; i <= R; i++) min = Math.min(min, arr[i]);
        } else {
            for (int i = L; i < (startBlock + 1) * blockSize; i++) min = Math.min(min, arr[i]);
            for (int b = startBlock + 1; b < endBlock; b++) min = Math.min(min, blockMin[b]);
            for (int i = endBlock * blockSize; i <= R; i++) min = Math.min(min, arr[i]);
        }
        return min;
    }
}