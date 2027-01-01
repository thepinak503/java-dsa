package com.dsa.stage04.strings;

import java.util.ArrayList;
import java.util.List;

public class SubstringSubsequence {

    public static long substringCount(String text) {
        requireText(text);
        long length = text.length();
        return length * (length + 1) / 2;
    }

    public static List<String> allSubstrings(String text) {
        requireText(text);
        List<String> substrings = new ArrayList<>();
        for (int start = 0; start < text.length(); start++) {
            for (int end = start + 1; end <= text.length(); end++) {
                substrings.add(text.substring(start, end));
            }
        }
        return substrings;
    }

    public static boolean isSubsequence(String candidate, String text) {
        requireText(candidate);
        requireText(text);
        int candidateIndex = 0;
        for (int textIndex = 0; textIndex < text.length() && candidateIndex < candidate.length(); textIndex++) {
            if (candidate.charAt(candidateIndex) == text.charAt(textIndex)) {
                candidateIndex++;
            }
        }
        return candidateIndex == candidate.length();
    }

    public static List<String> generateSubsequences(String text) {
        requireText(text);
        int length = text.length();
        if (length > 20) {
            throw new IllegalArgumentException("Length must be at most 20");
        }
        List<String> subsequences = new ArrayList<>(1 << length);
        int limit = 1 << length;
        for (int mask = 0; mask < limit; mask++) {
            StringBuilder builder = new StringBuilder();
            for (int index = 0; index < length; index++) {
                if ((mask & (1 << index)) != 0) {
                    builder.append(text.charAt(index));
                }
            }
            subsequences.add(builder.toString());
        }
        return subsequences;
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
