package com.dsa.stage15.advanced;

import java.util.Objects;

public final class Edge {

    private final int to;
    private final int weight;

    public Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }

    public int getTo() {
        return to;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Edge edge)) {
            return false;
        }
        return to == edge.to && weight == edge.weight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(to, weight);
    }

    @Override
    public String toString() {
        return "Edge{to=" + to + ", weight=" + weight + "}";
    }
}
