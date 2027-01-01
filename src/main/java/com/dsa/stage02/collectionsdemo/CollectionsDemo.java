package com.dsa.stage02.collectionsdemo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CollectionsDemo {
    public static List<Integer> sortedList(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        List<Integer> list = new ArrayList<>();
        for (int value : values) {
            list.add(value);
        }
        Collections.sort(list);
        return list;
    }

    public static Set<String> uniqueItems(List<String> items) {
        if (items == null) {
            throw new IllegalArgumentException("Items must not be null");
        }
        Set<String> unique = new LinkedHashSet<>();
        for (String item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Items must not contain null");
            }
            unique.add(item);
        }
        return unique;
    }

    public static Map<String, Integer> wordFrequencies(String sentence) {
        if (sentence == null) {
            throw new IllegalArgumentException("Sentence must not be null");
        }
        Map<String, Integer> frequencies = new HashMap<>();
        String trimmed = sentence.trim();
        if (trimmed.isEmpty()) {
            return frequencies;
        }
        String[] words = trimmed.toLowerCase().split("\\s+");
        for (String word : words) {
            frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
        }
        return frequencies;
    }

    public static List<String> queueDrain(List<String> items) {
        if (items == null) {
            throw new IllegalArgumentException("Items must not be null");
        }
        Queue<String> queue = new ArrayDeque<>();
        for (String item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Items must not contain null");
            }
            queue.offer(item);
        }
        List<String> drained = new ArrayList<>();
        while (!queue.isEmpty()) {
            drained.add(queue.poll());
        }
        return drained;
    }

    public static List<String> sortedWords(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("Words must not be null");
        }
        List<String> copy = new ArrayList<>();
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Words must not contain null");
            }
            copy.add(word);
        }
        Collections.sort(copy);
        return copy;
    }
}
