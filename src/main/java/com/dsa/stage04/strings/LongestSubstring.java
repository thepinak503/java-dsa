package com.dsa.stage04.strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstring {

    public static String longestUniqueSubstring(String text) {
        requireText(text);
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int bestStart = 0;
        int bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char current = text.charAt(right);
            Integer previous = lastSeen.get(current);
            if (previous != null && previous >= left) {
                left = previous + 1;
            }
            lastSeen.put(current, right);
            int windowLength = right - left + 1;
            if (windowLength > bestLength) {
                bestLength = windowLength;
                bestStart = left;
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    public static String longestUniqueSubstringBrute(String text) {
        requireText(text);
        int bestStart = 0;
        int bestLength = 0;
        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();
            for (int end = start; end < text.length(); end++) {
                char current = text.charAt(end);
                if (!seen.add(current)) {
                    break;
                }
                int length = end - start + 1;
                if (length > bestLength) {
                    bestLength = length;
                    bestStart = start;
                }
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    public static String longestWithAtMostKDistinct(String text, int k) {
        requireText(text);
        if (k < 0) {
            throw new IllegalArgumentException("K must be non-negative");
        }
        if (k == 0 || text.isEmpty()) {
            return "";
        }
        Map<Character, Integer> counts = new HashMap<>();
        int left = 0;
        int bestStart = 0;
        int bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char current = text.charAt(right);
            counts.put(current, counts.getOrDefault(current, 0) + 1);
            while (counts.size() > k) {
                char leftChar = text.charAt(left);
                int count = counts.get(leftChar);
                if (count == 1) {
                    counts.remove(leftChar);
                } else {
                    counts.put(leftChar, count - 1);
                }
                left++;
            }
            int windowLength = right - left + 1;
            if (windowLength > bestLength) {
                bestLength = windowLength;
                bestStart = left;
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    public static String longestWithAtMostKDistinctBrute(String text, int k) {
        requireText(text);
        if (k < 0) {
            throw new IllegalArgumentException("K must be non-negative");
        }
        if (k == 0) {
            return "";
        }
        int bestStart = 0;
        int bestLength = 0;
        for (int start = 0; start < text.length(); start++) {
            Map<Character, Integer> counts = new HashMap<>();
            for (int end = start; end < text.length(); end++) {
                char current = text.charAt(end);
                counts.put(current, counts.getOrDefault(current, 0) + 1);
                if (counts.size() > k) {
                    break;
                }
                int length = end - start + 1;
                if (length > bestLength) {
                    bestLength = length;
                    bestStart = start;
                }
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
