package com.dsa.stage12.heaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequent {

    public int[] topKFrequent(int[] values, int k) {
        Map<Integer, Integer> counts = countValues(values);
        validateK(counts, k);
        PriorityQueue<int[]> heap = new PriorityQueue<>(this::compareWorstFirst);
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            heap.offer(new int[]{entry.getKey(), entry.getValue()});
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return sortedValues(new ArrayList<>(heap));
    }

    public int[] topKFrequentBySorting(int[] values, int k) {
        Map<Integer, Integer> counts = countValues(values);
        validateK(counts, k);
        List<int[]> entries = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            entries.add(new int[]{entry.getKey(), entry.getValue()});
        }
        entries.sort(this::compareBestFirst);
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = entries.get(i)[0];
        }
        return result;
    }

    private Map<Integer, Integer> countValues(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : values) {
            counts.merge(value, 1, Integer::sum);
        }
        return counts;
    }

    private void validateK(Map<Integer, Integer> counts, int k) {
        if (k < 1 || k > counts.size()) {
            throw new IllegalArgumentException("k must be between 1 and distinct value count");
        }
    }

    private int compareWorstFirst(int[] first, int[] second) {
        if (first[1] != second[1]) {
            return Integer.compare(first[1], second[1]);
        }
        return Integer.compare(second[0], first[0]);
    }

    private int compareBestFirst(int[] first, int[] second) {
        if (first[1] != second[1]) {
            return Integer.compare(second[1], first[1]);
        }
        return Integer.compare(first[0], second[0]);
    }

    private int[] sortedValues(List<int[]> selected) {
        selected.sort(this::compareBestFirst);
        int[] result = new int[selected.size()];
        for (int i = 0; i < selected.size(); i++) {
            result[i] = selected.get(i)[0];
        }
        return result;
    }
}
