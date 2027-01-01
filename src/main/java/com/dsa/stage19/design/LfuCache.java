package com.dsa.stage19.design;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class LfuCache {
    private static class Node {
        int key, val, freq;
        Node(int k, int v) { key = k; val = v; freq = 1; }
    }
    private final int capacity;
    private int minFreq = 0;
    private final Map<Integer, Node> keyNode = new HashMap<>();
    private final Map<Integer, LinkedHashSet<Node>> freqNodes = new HashMap<>();
    public LfuCache(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.capacity = capacity;
    }
    public int get(int key) {
        Node node = keyNode.get(key);
        if (node == null) return -1;
        updateFrequency(node);
        return node.val;
    }
    public void put(int key, int value) {
        if (capacity == 0) return;
        Node node = keyNode.get(key);
        if (node != null) {
            node.val = value;
            updateFrequency(node);
        } else {
            if (keyNode.size() >= capacity) {
                LinkedHashSet<Node> lfu = freqNodes.get(minFreq);
                Node toRemove = lfu.iterator().next();
                lfu.remove(toRemove);
                keyNode.remove(toRemove.key);
            }
            Node newNode = new Node(key, value);
            keyNode.put(key, newNode);
            freqNodes.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(newNode);
            minFreq = 1;
        }
    }
    private void updateFrequency(Node node) {
        int f = node.freq;
        freqNodes.get(f).remove(node);
        if (freqNodes.get(f).isEmpty() && minFreq == f) minFreq++;
        node.freq++;
        freqNodes.computeIfAbsent(node.freq, k -> new LinkedHashSet<>()).add(node);
    }
}