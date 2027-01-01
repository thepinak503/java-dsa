package com.dsa.stage15.basics;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class ConnectedComponents {

    public int countComponents(AdjacencyListGraph graph) {
        return componentsList(graph).size();
    }

    public List<List<Integer>> componentsList(AdjacencyListGraph graph) {
        validateUndirected(graph);
        int vertexCount = graph.vertexCount();
        boolean[] visited = new boolean[vertexCount];
        List<List<Integer>> components = new ArrayList<>();
        for (int start = 0; start < vertexCount; start++) {
            if (visited[start]) {
                continue;
            }
            List<Integer> component = new ArrayList<>();
            Deque<Integer> queue = new ArrayDeque<>();
            visited[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                component.add(current);
                for (int neighbor : graph.neighbors(current)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.addLast(neighbor);
                    }
                }
            }
            Collections.sort(component);
            components.add(component);
        }
        return components;
    }

    private void validateUndirected(AdjacencyListGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException("Connected components require an undirected graph");
        }
    }
}
