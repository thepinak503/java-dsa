package com.dsa.stage15.basics;

public class CycleDetection {

    public boolean hasCycleUndirected(AdjacencyListGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException("Undirected cycle detection requires an undirected graph");
        }
        int vertexCount = graph.vertexCount();
        boolean[] visited = new boolean[vertexCount];
        for (int start = 0; start < vertexCount; start++) {
            if (!visited[start] && hasCycleUndirectedDfs(graph, start, -1, visited)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasCycleUndirectedDfs(AdjacencyListGraph graph, int vertex, int parent, boolean[] visited) {
        visited[vertex] = true;
        for (int neighbor : graph.neighbors(vertex)) {
            if (!visited[neighbor]) {
                if (hasCycleUndirectedDfs(graph, neighbor, vertex, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    public boolean hasCycleDirected(AdjacencyListGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (!graph.isDirected()) {
            throw new IllegalArgumentException("Directed cycle detection requires a directed graph");
        }
        int vertexCount = graph.vertexCount();
        int[] color = new int[vertexCount];
        for (int start = 0; start < vertexCount; start++) {
            if (color[start] == 0 && hasCycleDirectedDfs(graph, start, color)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasCycleDirectedDfs(AdjacencyListGraph graph, int vertex, int[] color) {
        color[vertex] = 1;
        for (int neighbor : graph.neighbors(vertex)) {
            if (color[neighbor] == 1) {
                return true;
            }
            if (color[neighbor] == 0 && hasCycleDirectedDfs(graph, neighbor, color)) {
                return true;
            }
        }
        color[vertex] = 2;
        return false;
    }
}
