package com.dsa.stage04.strings;

import java.util.ArrayList;
import java.util.List;

public class PatternSearch {

    public static int naiveSearch(String text, String pattern) {
        requireArguments(text, pattern);
        int textLength = text.length();
        int patternLength = pattern.length();
        if (patternLength == 0) {
            return 0;
        }
        for (int start = 0; start + patternLength <= textLength; start++) {
            int matched = 0;
            while (matched < patternLength && text.charAt(start + matched) == pattern.charAt(matched)) {
                matched++;
            }
            if (matched == patternLength) {
                return start;
            }
        }
        return -1;
    }

    public static List<Integer> findAllIndices(String text, String pattern) {
        requireArguments(text, pattern);
        int textLength = text.length();
        int patternLength = pattern.length();
        List<Integer> indices = new ArrayList<>();
        for (int start = 0; start + patternLength <= textLength; start++) {
            int matched = 0;
            while (matched < patternLength && text.charAt(start + matched) == pattern.charAt(matched)) {
                matched++;
            }
            if (matched == patternLength) {
                indices.add(start);
            }
        }
        return indices;
    }

    public static int countOccurrences(String text, String pattern) {
        return findAllIndices(text, pattern).size();
    }

    private static void requireArguments(String text, String pattern) {
        if (text == null || pattern == null) {
            throw new IllegalArgumentException("Text and pattern must not be null");
        }
    }
}
