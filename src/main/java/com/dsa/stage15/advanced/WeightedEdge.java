package com.dsa.stage15.advanced;

import java.util.Objects;

public final class WeightedEdge {

    private final int from;
    private final int to;
    private final int weight;

    public WeightedEdge(int from, int to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public int getFrom() {
        return from;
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
        if (!(other instanceof WeightedEdge edge)) {
            return false;
        }
        return from == edge.from && to == edge.to && weight == edge.weight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to, weight);
    }

    @Override
    public String toString() {
        return "WeightedEdge{from=" + from + ", to=" + to + ", weight=" + weight + "}";
    }
}
