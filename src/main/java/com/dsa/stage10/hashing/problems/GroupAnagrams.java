package com.dsa.stage10.hashing.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    public List<List<String>> groupAnagramsSortedKey(String[] words) {
        requireWords(words);
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public List<List<String>> groupAnagramsCountKey(String[] words) {
        requireWords(words);
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            String key = countKey(word);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    private static void requireWords(String[] words) {
        if (words == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Word must not be null");
            }
        }
    }

    private static String countKey(String word) {
        int[] counts = new int[26];
        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);
            if (letter < 'a' || letter > 'z') {
                throw new IllegalArgumentException("Count-key variant supports lowercase letters only");
            }
            counts[letter - 'a']++;
        }
        StringBuilder key = new StringBuilder();
        for (int count : counts) {
            key.append(count).append('#');
        }
        return key.toString();
    }
}
