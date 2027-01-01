package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.List;

public class EulerTour {
    private final int n;
    private final List<List<Integer>> tree;
    private final int[] tin, tout, euler, depth;
    private int timer = 0;
    public EulerTour(List<List<Integer>> tree, int root) {
        this.tree = tree;
        n = tree.size();
        tin = new int[n];
        tout = new int[n];
        euler = new int[2 * n];
        depth = new int[n];
        dfs(root, -1, 0);
    }
    private void dfs(int u, int p, int d) {
        tin[u] = timer;
        euler[timer] = u;
        depth[u] = d;
        timer++;
        for (int v : tree.get(u)) {
            if (v != p) dfs(v, u, d + 1);
        }
        tout[u] = timer;
        euler[timer] = u;
        timer++;
    }
    public boolean isAncestor(int u, int v) {
        return tin[u] <= tin[v] && tout[v] <= tout[u];
    }
    public int subtreeSum(int u, int[] values) {
        int sum = 0;
        for (int i = tin[u]; i <= tout[u]; i += 2) {
            sum += values[euler[i]];
        }
        return sum;
    }
    public int lca(int u, int v) {
        if (isAncestor(u, v)) return u;
        if (isAncestor(v, u)) return v;
        for (int i = tin[u]; i >= 0; i -= 2) {
            if (isAncestor(euler[i], v)) return euler[i];
        }
        return -1;
    }
}