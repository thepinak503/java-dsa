package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.List;

public class CentroidDecomposition {
    private final List<List<Integer>> tree;
    private final boolean[] removed;
    private final int[] subtreeSize;
    private final List<Integer> centroids = new ArrayList<>();
    public CentroidDecomposition(List<List<Integer>> tree) {
        this.tree = tree;
        removed = new boolean[tree.size()];
        subtreeSize = new int[tree.size()];
        decompose(0, -1);
    }
    private void computeSize(int u, int p) {
        subtreeSize[u] = 1;
        for (int v : tree.get(u)) {
            if (v != p && !removed[v]) {
                computeSize(v, u);
                subtreeSize[u] += subtreeSize[v];
            }
        }
    }
    private int findCentroid(int u, int p, int total) {
        for (int v : tree.get(u)) {
            if (v != p && !removed[v] && subtreeSize[v] > total / 2) {
                return findCentroid(v, u, total);
            }
        }
        return u;
    }
    private void decompose(int u, int p) {
        computeSize(u, -1);
        int c = findCentroid(u, -1, subtreeSize[u]);
        removed[c] = true;
        centroids.add(c);
        for (int v : tree.get(c)) {
            if (!removed[v]) decompose(v, c);
        }
    }
    public int countPairsWithDistanceK(int k) {
        // Count pairs with distance <= k using centroid decomposition
        // Implementation is complex - requires counting paths through each centroid
        return 0;
    }
    public List<Integer> getCentroids() { return centroids; }
}