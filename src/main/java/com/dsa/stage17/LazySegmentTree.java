package com.dsa.stage17;

public class LazySegmentTree {
    private final int n;
    private final int[] tree;
    private final int[] lazy;
    public LazySegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        lazy = new int[4 * n];
        build(arr, 1, 0, n - 1);
    }
    private void build(int[] arr, int node, int l, int r) {
        if (l == r) { tree[node] = arr[l]; return; }
        int mid = (l + r) / 2;
        build(arr, node * 2, l, mid);
        build(arr, node * 2 + 1, mid + 1, r);
        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }
    private void push(int node, int l, int r) {
        if (lazy[node] != 0) {
            tree[node] += lazy[node] * (r - l + 1);
            if (l != r) {
                lazy[node * 2] += lazy[node];
                lazy[node * 2 + 1] += lazy[node];
            }
            lazy[node] = 0;
        }
    }
    public void rangeAdd(int L, int R, int val) { update(1, 0, n - 1, L, R, val); }
    private void update(int node, int l, int r, int L, int R, int val) {
        push(node, l, r);
        if (L > r || R < l) return;
        if (L <= l && r <= R) {
            lazy[node] += val;
            push(node, l, r);
            return;
        }
        int mid = (l + r) / 2;
        update(node * 2, l, mid, L, R, val);
        update(node * 2 + 1, mid + 1, r, L, R, val);
        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }
    public int rangeSum(int L, int R) { return query(1, 0, n - 1, L, R); }
    private int query(int node, int l, int r, int L, int R) {
        push(node, l, r);
        if (L > r || R < l) return 0;
        if (L <= l && r <= R) return tree[node];
        int mid = (l + r) / 2;
        return query(node * 2, l, mid, L, R) + query(node * 2 + 1, mid + 1, r, L, R);
    }
    public int pointQuery(int idx) { return pointQuery(1, 0, n - 1, idx); }
    private int pointQuery(int node, int l, int r, int idx) {
        push(node, l, r);
        if (l == r) return tree[node];
        int mid = (l + r) / 2;
        return idx <= mid ? pointQuery(node * 2, l, mid, idx)
                          : pointQuery(node * 2 + 1, mid + 1, r, idx);
    }
}