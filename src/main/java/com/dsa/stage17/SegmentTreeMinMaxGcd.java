package com.dsa.stage17;

public class SegmentTreeMinMaxGcd {
    private final int n;
    private final int[] tree;
    private final int op;
    public static final int MIN = 0, MAX = 1, GCD = 2;
    public SegmentTreeMinMaxGcd(int[] arr, int operation) {
        n = arr.length;
        tree = new int[4 * n];
        op = operation;
        build(arr, 1, 0, n - 1);
    }
    private int combine(int a, int b) {
        return switch (op) {
            case MIN -> Math.min(a, b);
            case MAX -> Math.max(a, b);
            case GCD -> gcd(a, b);
            default -> throw new IllegalArgumentException("Invalid operation");
        };
    }
    private int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }
    private void build(int[] arr, int node, int l, int r) {
        if (l == r) { tree[node] = arr[l]; return; }
        int mid = (l + r) / 2;
        build(arr, node * 2, l, mid);
        build(arr, node * 2 + 1, mid + 1, r);
        tree[node] = combine(tree[node * 2], tree[node * 2 + 1]);
    }
    public int rangeQuery(int L, int R) { return query(1, 0, n - 1, L, R); }
    private int query(int node, int l, int r, int L, int R) {
        if (L > r || R < l) return op == MIN ? Integer.MAX_VALUE : (op == MAX ? Integer.MIN_VALUE : 0);
        if (L <= l && r <= R) return tree[node];
        int mid = (l + r) / 2;
        return combine(query(node * 2, l, mid, L, R), query(node * 2 + 1, mid + 1, r, L, R));
    }
    public void pointUpdate(int idx, int val) { update(1, 0, n - 1, idx, val); }
    private void update(int node, int l, int r, int idx, int val) {
        if (l == r) { tree[node] = val; return; }
        int mid = (l + r) / 2;
        if (idx <= mid) update(node * 2, l, mid, idx, val);
        else update(node * 2 + 1, mid + 1, r, idx, val);
        tree[node] = combine(tree[node * 2], tree[node * 2 + 1]);
    }
}