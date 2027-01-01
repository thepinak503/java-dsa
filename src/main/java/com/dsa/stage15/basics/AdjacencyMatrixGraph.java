package com.dsa.stage15.basics;

import java.util.ArrayList;
import java.util.List;

public class AdjacencyMatrixGraph {

    private final int vertexCount;
    private final boolean directed;
    private final boolean[][] matrix;
    private int edgeCount;

    public AdjacencyMatrixGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Vertex count must not be negative: " + vertexCount);
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.matrix = new boolean[vertexCount][vertexCount];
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
        if (matrix[from][to]) {
            return false;
        }
        matrix[from][to] = true;
        if (!directed) {
            matrix[to][from] = true;
        }
        edgeCount++;
        return true;
    }

    public boolean removeEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        if (!matrix[from][to]) {
            return false;
        }
        matrix[from][to] = false;
        if (!directed) {
            matrix[to][from] = false;
        }
        edgeCount--;
        return true;
    }

    public boolean hasEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        return matrix[from][to];
    }

    public List<Integer> neighbors(int vertex) {
        validateVertex(vertex);
        List<Integer> result = new ArrayList<>();
        for (int candidate = 0; candidate < vertexCount; candidate++) {
            if (matrix[vertex][candidate]) {
                result.add(candidate);
            }
        }
        return result;
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
