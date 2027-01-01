package com.dsa.stage04.strings;

import java.util.List;

public class StringBuilderOps {

    public static String concat(List<String> parts) {
        if (parts == null) {
            throw new IllegalArgumentException("Parts must not be null");
        }
        StringBuilder builder = new StringBuilder();
        for (String part : parts) {
            if (part == null) {
                throw new IllegalArgumentException("Parts must not contain null");
            }
            builder.append(part);
        }
        return builder.toString();
    }

    public static String repeat(String text, int times) {
        requireText(text);
        if (times < 0) {
            throw new IllegalArgumentException("Times must be non-negative");
        }
        StringBuilder builder = new StringBuilder();
        for (int count = 0; count < times; count++) {
            builder.append(text);
        }
        return builder.toString();
    }

    public static String reverse(String text) {
        requireText(text);
        return new StringBuilder(text).reverse().toString();
    }

    public static String insertAt(String text, int index, String insertion) {
        requireText(text);
        requireText(insertion);
        if (index < 0 || index > text.length()) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        return new StringBuilder(text).insert(index, insertion).toString();
    }

    public static String deleteRange(String text, int start, int end) {
        requireText(text);
        validateRange(text.length(), start, end);
        return new StringBuilder(text).delete(start, end).toString();
    }

    public static String replaceRange(String text, int start, int end, String replacement) {
        requireText(text);
        requireText(replacement);
        validateRange(text.length(), start, end);
        return new StringBuilder(text).replace(start, end, replacement).toString();
    }

    private static void validateRange(int length, int start, int end) {
        if (start < 0 || end < start || end > length) {
            throw new IllegalArgumentException("Invalid range: " + start + " to " + end);
        }
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
