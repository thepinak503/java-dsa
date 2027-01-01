package com.dsa.stage15.basics;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class GraphTraversals {

    public List<Integer> bfsOrder(AdjacencyListGraph graph, int source) {
        validateSource(graph, source);
        boolean[] visited = new boolean[graph.vertexCount()];
        List<Integer> order = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        visited[source] = true;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int current = queue.removeFirst();
            order.add(current);
            for (int neighbor : graph.neighbors(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.addLast(neighbor);
                }
            }
        }
        return order;
    }

    public int[] bfsDistances(AdjacencyListGraph graph, int source) {
        validateSource(graph, source);
        int[] distance = new int[graph.vertexCount()];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[source] = 0;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int current = queue.removeFirst();
            for (int neighbor : graph.neighbors(current)) {
                if (distance[neighbor] == -1) {
                    distance[neighbor] = distance[current] + 1;
                    queue.addLast(neighbor);
                }
            }
        }
        return distance;
    }

    public List<Integer> dfsOrderRecursive(AdjacencyListGraph graph, int source) {
        validateSource(graph, source);
        boolean[] visited = new boolean[graph.vertexCount()];
        List<Integer> order = new ArrayList<>();
        dfsRecursive(graph, source, visited, order);
        return order;
    }

    private void dfsRecursive(AdjacencyListGraph graph, int vertex, boolean[] visited, List<Integer> order) {
        visited[vertex] = true;
        order.add(vertex);
        for (int neighbor : graph.neighbors(vertex)) {
            if (!visited[neighbor]) {
                dfsRecursive(graph, neighbor, visited, order);
            }
        }
    }

    public List<Integer> dfsOrderIterative(AdjacencyListGraph graph, int source) {
        validateSource(graph, source);
        boolean[] visited = new boolean[graph.vertexCount()];
        List<Integer> order = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        visited[source] = true;
        stack.push(source);
        while (!stack.isEmpty()) {
            int current = stack.pop();
            order.add(current);
            List<Integer> neighbors = graph.neighbors(current);
            for (int index = neighbors.size() - 1; index >= 0; index--) {
                int neighbor = neighbors.get(index);
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }
        return order;
    }

    private void validateSource(AdjacencyListGraph graph, int source) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (source < 0 || source >= graph.vertexCount()) {
            throw new IllegalArgumentException("Invalid source vertex: " + source);
        }
    }
}
