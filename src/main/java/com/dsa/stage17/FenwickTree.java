package com.dsa.stage17;

public class FenwickTree {
    private final int n;
    private final int[] bit;
    public FenwickTree(int n) { this.n = n; bit = new int[n + 1]; }
    public FenwickTree(int[] arr) {
        n = arr.length;
        bit = new int[n + 1];
        for (int i = 0; i < n; i++) add(i, arr[i]);
    }
    public void add(int idx, int val) {
        for (int i = idx + 1; i <= n; i += i & -i) bit[i] += val;
    }
    public int prefixSum(int idx) {
        int sum = 0;
        for (int i = idx + 1; i > 0; i -= i & -i) sum += bit[i];
        return sum;
    }
    public int rangeSum(int L, int R) {
        return prefixSum(R) - (L > 0 ? prefixSum(L - 1) : 0);
    }
    public int lowerBound(int target) {
        if (target <= 0) return -1;
        int idx = 0, sum = 0;
        for (int i = Integer.highestOneBit(n); i > 0; i >>= 1) {
            int next = idx + i;
            if (next <= n && sum + bit[next] < target) {
                idx = next;
                sum += bit[next];
            }
        }
        return idx < n ? idx : -1;
    }
}