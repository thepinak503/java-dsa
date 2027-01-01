package com.dsa.stage04.strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class AnagramChecker {

    public static boolean isAnagramBySorting(String first, String second) {
        requireText(first);
        requireText(second);
        if (first.length() != second.length()) {
            return false;
        }
        char[] firstChars = first.toCharArray();
        char[] secondChars = second.toCharArray();
        Arrays.sort(firstChars);
        Arrays.sort(secondChars);
        return Arrays.equals(firstChars, secondChars);
    }

    public static boolean isAnagramByCounting(String first, String second) {
        requireText(first);
        requireText(second);
        if (first.length() != second.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int index = 0; index < first.length(); index++) {
            char current = first.charAt(index);
            counts.put(current, counts.getOrDefault(current, 0) + 1);
        }
        for (int index = 0; index < second.length(); index++) {
            char current = second.charAt(index);
            Integer count = counts.get(current);
            if (count == null || count == 0) {
                return false;
            }
            if (count == 1) {
                counts.remove(current);
            } else {
                counts.put(current, count - 1);
            }
        }
        return counts.isEmpty();
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
