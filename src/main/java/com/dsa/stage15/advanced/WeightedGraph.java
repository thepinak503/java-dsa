package com.dsa.stage15.advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WeightedGraph {

    private final int vertexCount;
    private final boolean directed;
    private final List<List<Edge>> adjacency;
    private final List<WeightedEdge> edges;

    public WeightedGraph(int vertexCount) {
        this(vertexCount, false);
    }

    public WeightedGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Vertex count must not be negative");
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.adjacency = new ArrayList<>(vertexCount);
        for (int i = 0; i < vertexCount; i++) {
            adjacency.add(new ArrayList<>());
        }
        this.edges = new ArrayList<>();
    }

    public int getVertexCount() {
        return vertexCount;
    }

    public boolean isDirected() {
        return directed;
    }

    public void addEdge(int from, int to, int weight) {
        validateVertex(from);
        validateVertex(to);
        adjacency.get(from).add(new Edge(to, weight));
        if (!directed) {
            adjacency.get(to).add(new Edge(from, weight));
        }
        edges.add(new WeightedEdge(from, to, weight));
    }

    public void addEdge(int from, int to) {
        addEdge(from, to, 1);
    }

    public List<Edge> getNeighbors(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(adjacency.get(vertex));
    }

    public List<WeightedEdge> getEdges() {
        return Collections.unmodifiableList(edges);
    }

    public int getEdgeCount() {
        return edges.size();
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
