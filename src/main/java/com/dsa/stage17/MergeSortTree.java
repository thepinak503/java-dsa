package com.dsa.stage17;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSortTree {
    private final int n;
    private final List<Integer>[] tree;
    @SuppressWarnings("unchecked")
    public MergeSortTree(int[] arr) {
        n = arr.length;
        tree = new ArrayList[4 * n];
        for (int i = 0; i < tree.length; i++) tree[i] = new ArrayList<>();
        build(arr, 1, 0, n - 1);
    }
    private void build(int[] arr, int node, int l, int r) {
        if (l == r) { tree[node].add(arr[l]); return; }
        int mid = (l + r) / 2;
        build(arr, node * 2, l, mid);
        build(arr, node * 2 + 1, mid + 1, r);
        merge(tree[node * 2], tree[node * 2 + 1], tree[node]);
    }
    private void merge(List<Integer> a, List<Integer> b, List<Integer> res) {
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) res.add(a.get(i++));
            else res.add(b.get(j++));
        }
        while (i < a.size()) res.add(a.get(i++));
        while (j < b.size()) res.add(b.get(j++));
    }
    public int countLessOrEqual(int L, int R, int x) {
        return query(1, 0, n - 1, L, R, x);
    }
    private int query(int node, int l, int r, int L, int R, int x) {
        if (L > r || R < l) return 0;
        if (L <= l && r <= R) {
            return upperBound(tree[node], x);
        }
        int mid = (l + r) / 2;
        return query(node * 2, l, mid, L, R, x) + query(node * 2 + 1, mid + 1, r, L, R, x);
    }
    private int upperBound(List<Integer> list, int x) {
        int l = 0, r = list.size();
        while (l < r) {
            int m = (l + r) / 2;
            if (list.get(m) <= x) l = m + 1;
            else r = m;
        }
        return l;
    }
}