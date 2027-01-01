package com.dsa.stage04.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringPermutations {

    public static List<String> permutationsDistinct(String text) {
        requireText(text);
        char[] characters = text.toCharArray();
        Arrays.sort(characters);
        for (int index = 1; index < characters.length; index++) {
            if (characters[index] == characters[index - 1]) {
                throw new IllegalArgumentException("Characters must be distinct");
            }
        }
        List<String> permutations = new ArrayList<>();
        boolean[] used = new boolean[characters.length];
        build(characters, used, new StringBuilder(), permutations, false);
        return permutations;
    }

    public static List<String> permutationsWithDuplicates(String text) {
        requireText(text);
        char[] characters = text.toCharArray();
        Arrays.sort(characters);
        List<String> permutations = new ArrayList<>();
        boolean[] used = new boolean[characters.length];
        build(characters, used, new StringBuilder(), permutations, true);
        return permutations;
    }

    private static void build(char[] characters, boolean[] used, StringBuilder current, List<String> permutations, boolean skipDuplicates) {
        if (current.length() == characters.length) {
            permutations.add(current.toString());
            return;
        }
        for (int index = 0; index < characters.length; index++) {
            if (used[index]) {
                continue;
            }
            if (skipDuplicates && index > 0 && characters[index] == characters[index - 1] && !used[index - 1]) {
                continue;
            }
            used[index] = true;
            current.append(characters[index]);
            build(characters, used, current, permutations, skipDuplicates);
            current.deleteCharAt(current.length() - 1);
            used[index] = false;
        }
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
