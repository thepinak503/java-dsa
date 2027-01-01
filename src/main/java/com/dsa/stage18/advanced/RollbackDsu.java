package com.dsa.stage18.advanced;

import java.util.ArrayDeque;
import java.util.Deque;

public class RollbackDsu {
    private final int[] parent, size;
    private final Deque<Change> history = new ArrayDeque<>();
    private int components;
    public RollbackDsu(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        components = n;
    }
    public int find(int x) {
        while (parent[x] != x) x = parent[x];
        return x;
    }
    public boolean union(int a, int b) {
        a = find(a); b = find(b);
        if (a == b) { history.push(null); return false; }
        if (size[a] < size[b]) { int t = a; a = b; b = t; }
        history.push(new Change(b, parent[b], size[a]));
        parent[b] = a;
        size[a] += size[b];
        components--;
        return true;
    }
    public void rollback() {
        Change c = history.pop();
        if (c == null) return;
        int a = parent[c.b];
        size[a] = c.sizeA;
        parent[c.b] = c.parentB;
        components++;
    }
    public void snapshot() { history.push(new Change(-1, -1, -1)); }
    public void rollbackToSnapshot() {
        while (!history.isEmpty()) {
            Change c = history.pop();
            if (c.b == -1) break;
            int a = parent[c.b];
            size[a] = c.sizeA;
            parent[c.b] = c.parentB;
            components++;
        }
    }
    public boolean connected(int a, int b) { return find(a) == find(b); }
    public int componentCount() { return components; }
    private static class Change {
        int b, parentB, sizeA;
        Change(int b, int parentB, int sizeA) { this.b = b; this.parentB = parentB; this.sizeA = sizeA; }
    }
}