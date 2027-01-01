package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LcaBinaryLifting {
    private final int n;
    private final int LOG;
    private final int[] depth;
    private final int[][] up;
    public LcaBinaryLifting(List<List<Integer>> tree, int root) {
        n = tree.size();
        LOG = (int) (Math.log(n) / Math.log(2)) + 2;
        depth = new int[n];
        up = new int[LOG][n];
        dfs(tree, root, -1, 0);
        for (int i = 1; i < LOG; i++) {
            for (int v = 0; v < n; v++) {
                up[i][v] = up[i - 1][up[i - 1][v]];
            }
        }
    }
    private void dfs(List<List<Integer>> tree, int u, int p, int d) {
        depth[u] = d;
        up[0][u] = (p == -1 ? u : p);
        for (int v : tree.get(u)) {
            if (v != p) dfs(tree, v, u, d + 1);
        }
    }
    public int lca(int u, int v) {
        if (depth[u] < depth[v]) { int t = u; u = v; v = t; }
        int diff = depth[u] - depth[v];
        for (int i = 0; i < LOG; i++) if ((diff >> i & 1) == 1) u = up[i][u];
        if (u == v) return u;
        for (int i = LOG - 1; i >= 0; i--) {
            if (up[i][u] != up[i][v]) { u = up[i][u]; v = up[i][v]; }
        }
        return up[0][u];
    }
    public int distance(int u, int v) {
        int l = lca(u, v);
        return depth[u] + depth[v] - 2 * depth[l];
    }
}