package com.dsa.stage15.advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MstResult {

    private final long totalWeight;
    private final List<WeightedEdge> edges;
    private final boolean connected;

    public MstResult(long totalWeight, List<WeightedEdge> edges, boolean connected) {
        this.totalWeight = totalWeight;
        this.edges = Collections.unmodifiableList(new ArrayList<>(edges));
        this.connected = connected;
    }

    public long getTotalWeight() {
        return totalWeight;
    }

    public List<WeightedEdge> getEdges() {
        return edges;
    }

    public boolean isConnected() {
        return connected;
    }
}
