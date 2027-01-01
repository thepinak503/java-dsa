package com.dsa.stage04.strings;

public class LongestCommonPrefix {

    public static String longestCommonPrefixPairwise(String[] words) {
        validate(words);
        if (words.length == 0) {
            return "";
        }
        String prefix = words[0];
        for (int index = 1; index < words.length && !prefix.isEmpty(); index++) {
            prefix = commonPrefix(prefix, words[index]);
        }
        return prefix;
    }

    public static String longestCommonPrefixVertical(String[] words) {
        validate(words);
        if (words.length == 0) {
            return "";
        }
        String first = words[0];
        for (int characterIndex = 0; characterIndex < first.length(); characterIndex++) {
            char expected = first.charAt(characterIndex);
            for (int wordIndex = 1; wordIndex < words.length; wordIndex++) {
                String word = words[wordIndex];
                if (characterIndex >= word.length() || word.charAt(characterIndex) != expected) {
                    return first.substring(0, characterIndex);
                }
            }
        }
        return first;
    }

    private static String commonPrefix(String first, String second) {
        int limit = Math.min(first.length(), second.length());
        int index = 0;
        while (index < limit && first.charAt(index) == second.charAt(index)) {
            index++;
        }
        return first.substring(0, index);
    }

    private static void validate(String[] words) {
        if (words == null) {
            throw new IllegalArgumentException("Words must not be null");
        }
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Words must not contain null");
            }
        }
    }
}
