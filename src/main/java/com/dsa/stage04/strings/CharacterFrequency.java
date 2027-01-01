package com.dsa.stage04.strings;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterFrequency {

    public static Map<Character, Integer> frequencyMap(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        Map<Character, Integer> frequencies = new LinkedHashMap<>();
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            frequencies.put(current, frequencies.getOrDefault(current, 0) + 1);
        }
        return frequencies;
    }

    public static Character firstNonRepeating(String text) {
        Map<Character, Integer> frequencies = frequencyMap(text);
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (frequencies.get(current) == 1) {
                return current;
            }
        }
        return null;
    }
}
