package com.dsa.stage20.streams;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class StreamCollectors {

    private StreamCollectors() {
    }

    public static Map<Integer, List<String>> groupWordsByLength(List<String> words) {
        List<String> safe = StreamBasics.requireWords(words);
        return safe.stream()
                .collect(Collectors.groupingBy(String::length));
    }

    public static Map<Boolean, List<Integer>> partitionEvenOdd(List<Integer> numbers) {
        List<Integer> safe = StreamBasics.requireNumbers(numbers);
        return safe.stream()
                .collect(Collectors.partitioningBy(number -> number % 2 == 0));
    }

    public static Map<Character, Long> countWordsByInitial(List<String> words) {
        List<String> safe = requireNonEmptyWords(words);
        return safe.stream()
                .collect(Collectors.groupingBy(word -> word.charAt(0), Collectors.counting()));
    }

    public static String joinWords(List<String> words, String delimiter) {
        List<String> safe = StreamBasics.requireWords(words);
        if (delimiter == null) {
            throw new IllegalArgumentException("delimiter must not be null");
        }
        return safe.stream()
                .collect(Collectors.joining(delimiter, "[", "]"));
    }

    public static int totalWordLength(List<String> words) {
        List<String> safe = StreamBasics.requireWords(words);
        return safe.stream()
                .collect(Collectors.summingInt(String::length));
    }

    public static Map<String, Integer> countOccurrences(List<String> words) {
        List<String> safe = StreamBasics.requireWords(words);
        return safe.stream()
                .collect(Collectors.toMap(word -> word, word -> 1, Integer::sum, LinkedHashMap::new));
    }

    private static List<String> requireNonEmptyWords(List<String> words) {
        List<String> safe = StreamBasics.requireWords(words);
        for (String word : safe) {
            if (word.isEmpty()) {
                throw new IllegalArgumentException("words must not contain empty strings");
            }
        }
        return safe;
    }
}
