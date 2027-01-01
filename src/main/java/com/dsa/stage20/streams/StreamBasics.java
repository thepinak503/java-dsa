package com.dsa.stage20.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public final class StreamBasics {

    private StreamBasics() {
    }

    public static List<Integer> evenSquaresSortedDistinct(List<Integer> numbers, int limit) {
        List<Integer> safe = requireNumbers(numbers);
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        return safe.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .distinct()
                .sorted()
                .limit(limit)
                .collect(Collectors.toList());
    }

    public static List<String> normalizedWords(List<String> words, int skip) {
        List<String> safe = requireWords(words);
        if (skip < 0) {
            throw new IllegalArgumentException("skip must not be negative");
        }
        return safe.stream()
                .map(String::trim)
                .map(word -> word.toLowerCase(Locale.ROOT))
                .filter(word -> !word.isEmpty())
                .sorted()
                .distinct()
                .skip(skip)
                .collect(Collectors.toList());
    }

    public static List<String> skipAndLimit(List<String> items, int skip, int limit) {
        List<String> safe = requireWords(items);
        if (skip < 0) {
            throw new IllegalArgumentException("skip must not be negative");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        return safe.stream()
                .skip(skip)
                .limit(limit)
                .collect(Collectors.toList());
    }

    static List<Integer> requireNumbers(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers must not be null");
        }
        List<Integer> copy = new ArrayList<>(numbers);
        for (Integer number : copy) {
            if (number == null) {
                throw new IllegalArgumentException("numbers must not contain null");
            }
        }
        return copy;
    }

    static List<String> requireWords(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("words must not be null");
        }
        List<String> copy = new ArrayList<>(words);
        for (String word : copy) {
            if (word == null) {
                throw new IllegalArgumentException("words must not contain null");
            }
        }
        return copy;
    }
}
