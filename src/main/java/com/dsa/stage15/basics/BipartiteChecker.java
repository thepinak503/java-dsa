package com.dsa.stage15.basics;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class BipartiteChecker {

    public boolean isBipartite(AdjacencyListGraph graph) {
        return twoColoring(graph) != null;
    }

    public int[] twoColoring(AdjacencyListGraph graph) {
        validateUndirected(graph);
        int vertexCount = graph.vertexCount();
        int[] color = new int[vertexCount];
        Arrays.fill(color, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        for (int start = 0; start < vertexCount; start++) {
            if (color[start] != -1) {
                continue;
            }
            color[start] = 0;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                for (int neighbor : graph.neighbors(current)) {
                    if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[current];
                        queue.addLast(neighbor);
                    } else if (color[neighbor] == color[current]) {
                        return null;
                    }
                }
            }
        }
        return color;
    }

    private void validateUndirected(AdjacencyListGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException("Bipartite checking requires an undirected graph");
        }
    }
}
