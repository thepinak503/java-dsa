package com.dsa.stage15.basics;

import java.util.ArrayList;
import java.util.List;

public class AdjacencyListGraph {

    private final int vertexCount;
    private final boolean directed;
    private final List<List<Integer>> adjacency;
    private int edgeCount;

    public AdjacencyListGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Vertex count must not be negative: " + vertexCount);
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.adjacency = new ArrayList<>();
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            this.adjacency.add(new ArrayList<>());
        }
    }

    public int vertexCount() {
        return vertexCount;
    }

    public boolean isDirected() {
        return directed;
    }

    public int edgeCount() {
        return edgeCount;
    }

    public boolean addEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        if (adjacency.get(from).contains(to)) {
            return false;
        }
        adjacency.get(from).add(to);
        if (!directed && from != to) {
            adjacency.get(to).add(from);
        }
        edgeCount++;
        return true;
    }

    public boolean removeEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        if (!adjacency.get(from).remove(Integer.valueOf(to))) {
            return false;
        }
        if (!directed && from != to) {
            adjacency.get(to).remove(Integer.valueOf(from));
        }
        edgeCount--;
        return true;
    }

    public boolean hasEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        return adjacency.get(from).contains(to);
    }

    public List<Integer> neighbors(int vertex) {
        validateVertex(vertex);
        return new ArrayList<>(adjacency.get(vertex));
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
