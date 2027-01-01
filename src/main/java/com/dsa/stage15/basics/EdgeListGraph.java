package com.dsa.stage15.basics;

import java.util.ArrayList;
import java.util.List;

public class EdgeListGraph {

    public record Edge(int from, int to) {
    }

    private final int vertexCount;
    private final boolean directed;
    private final List<Edge> edges;

    public EdgeListGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Vertex count must not be negative: " + vertexCount);
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.edges = new ArrayList<>();
    }

    public int vertexCount() {
        return vertexCount;
    }

    public boolean isDirected() {
        return directed;
    }

    public int edgeCount() {
        return edges.size();
    }

    public boolean addEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        if (hasEdge(from, to)) {
            return false;
        }
        edges.add(new Edge(from, to));
        return true;
    }

    public boolean removeEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        for (int index = 0; index < edges.size(); index++) {
            if (matches(edges.get(index), from, to)) {
                edges.remove(index);
                return true;
            }
        }
        return false;
    }

    public boolean hasEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        for (Edge edge : edges) {
            if (matches(edge, from, to)) {
                return true;
            }
        }
        return false;
    }

    public List<Integer> neighbors(int vertex) {
        validateVertex(vertex);
        List<Integer> result = new ArrayList<>();
        for (Edge edge : edges) {
            if (edge.from() == vertex) {
                result.add(edge.to());
            }
            if (!directed && edge.to() == vertex && edge.from() != vertex) {
                result.add(edge.from());
            }
        }
        return result;
    }

    public List<Edge> edges() {
        return new ArrayList<>(edges);
    }

    private boolean matches(Edge edge, int from, int to) {
        if (directed) {
            return edge.from() == from && edge.to() == to;
        }
        return (edge.from() == from && edge.to() == to)
                || (edge.from() == to && edge.to() == from);
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
