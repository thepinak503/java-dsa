package com.dsa.stage10.hashing.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapSetPractice {

    public boolean containsDuplicate(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Integer> seen = new HashSet<>();
        for (int value : numbers) {
            if (!seen.add(value)) {
                return true;
            }
        }
        return false;
    }

    public int[] intersection(int[] first, int[] second) {
        requireArray(first);
        requireArray(second);
        Set<Integer> firstSet = toSet(first);
        Set<Integer> secondSet = toSet(second);
        List<Integer> common = new ArrayList<>();
        for (int value : firstSet) {
            if (secondSet.contains(value)) {
                common.add(value);
            }
        }
        return toSortedArray(common);
    }

    public int[] union(int[] first, int[] second) {
        requireArray(first);
        requireArray(second);
        Set<Integer> combined = toSet(first);
        for (int value : second) {
            combined.add(value);
        }
        return toSortedArray(combined);
    }

    public int[] symmetricDifference(int[] first, int[] second) {
        requireArray(first);
        requireArray(second);
        Set<Integer> firstSet = toSet(first);
        Set<Integer> secondSet = toSet(second);
        List<Integer> result = new ArrayList<>();
        for (int value : firstSet) {
            if (!secondSet.contains(value)) {
                result.add(value);
            }
        }
        for (int value : secondSet) {
            if (!firstSet.contains(value)) {
                result.add(value);
            }
        }
        return toSortedArray(result);
    }

    public int firstUniqueCharacter(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            counts.put(current, counts.getOrDefault(current, 0) + 1);
        }
        for (int i = 0; i < text.length(); i++) {
            if (counts.get(text.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    private static void requireArray(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
    }

    private static Set<Integer> toSet(int[] numbers) {
        Set<Integer> result = new HashSet<>();
        for (int value : numbers) {
            result.add(value);
        }
        return result;
    }

    private static int[] toSortedArray(Iterable<Integer> values) {
        List<Integer> list = new ArrayList<>();
        for (int value : values) {
            list.add(value);
        }
        Collections.sort(list);
        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }
}
