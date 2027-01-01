package com.dsa.stage17;

import java.util.Arrays;

public class IterativeSegmentTree {
    private final int n;
    private final int[] tree;
    public IterativeSegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[2 * n];
        System.arraycopy(arr, 0, tree, n, n);
        for (int i = n - 1; i > 0; i--) tree[i] = tree[i * 2] + tree[i * 2 + 1];
    }
    public int rangeSum(int L, int R) {
        int sum = 0;
        L += n; R += n;
        while (L <= R) {
            if ((L & 1) == 1) sum += tree[L++];
            if ((R & 1) == 0) sum += tree[R--];
            L >>= 1; R >>= 1;
        }
        return sum;
    }
    public void pointUpdate(int idx, int val) {
        idx += n;
        tree[idx] = val;
        for (idx >>= 1; idx > 0; idx >>= 1) {
            tree[idx] = tree[idx * 2] + tree[idx * 2 + 1];
        }
    }
}