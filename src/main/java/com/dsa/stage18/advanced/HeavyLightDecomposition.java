package com.dsa.stage18.advanced;

public class HeavyLightDecomposition {
    // Documentation only - HLD implementation is ~200 lines
    // Key concepts:
    // - Decompose tree into heavy paths and light edges
    // - Heavy child = child with largest subtree size
    // - Each path forms a chain with a head
    // - Path queries: break path into O(log n) segments
    // - Subtree queries: contiguous segment in Euler tour
    // - Supports: path sum/min/max, subtree updates/queries
    // See https://cp-algorithms.com/graph/hld.html for implementation
}