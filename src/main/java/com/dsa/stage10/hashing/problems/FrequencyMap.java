package com.dsa.stage10.hashing.problems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FrequencyMap {

    public Map<Integer, Integer> frequencies(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : numbers) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }
        return counts;
    }

    public int mostFrequent(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        Map<Integer, Integer> counts = frequencies(numbers);
        int bestValue = numbers[0];
        int bestCount = -1;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int value = entry.getKey();
            int count = entry.getValue();
            if (count > bestCount || (count == bestCount && value < bestValue)) {
                bestValue = value;
                bestCount = count;
            }
        }
        return bestValue;
    }

    public String sortCharactersByFrequency(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            counts.put(current, counts.getOrDefault(current, 0) + 1);
        }
        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort(Comparator
                .comparingInt((Map.Entry<Character, Integer> entry) -> entry.getValue())
                .reversed()
                .thenComparingInt(entry -> entry.getKey()));
        StringBuilder result = new StringBuilder(text.length());
        for (Map.Entry<Character, Integer> entry : entries) {
            for (int i = 0; i < entry.getValue(); i++) {
                result.append(entry.getKey());
            }
        }
        return result.toString();
    }
}
