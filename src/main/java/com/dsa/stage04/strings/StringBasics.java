package com.dsa.stage04.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StringBasics {

    public static int length(String text) {
        requireText(text);
        return text.length();
    }

    public static boolean isEmpty(String text) {
        requireText(text);
        return text.isEmpty();
    }

    public static char charAt(String text, int index) {
        requireText(text);
        return text.charAt(index);
    }

    public static String substring(String text, int beginIndex, int endIndex) {
        requireText(text);
        return text.substring(beginIndex, endIndex);
    }

    public static int indexOf(String text, String target) {
        requireText(text);
        requireText(target);
        return text.indexOf(target);
    }

    public static boolean contains(String text, String target) {
        requireText(text);
        requireText(target);
        return text.contains(target);
    }

    public static boolean equalsIgnoreCase(String first, String second) {
        requireText(first);
        requireText(second);
        return first.equalsIgnoreCase(second);
    }

    public static String toUpperCase(String text) {
        requireText(text);
        return text.toUpperCase(Locale.ROOT);
    }

    public static String toLowerCase(String text) {
        requireText(text);
        return text.toLowerCase(Locale.ROOT);
    }

    public static String trim(String text) {
        requireText(text);
        return text.trim();
    }

    public static String strip(String text) {
        requireText(text);
        return text.strip();
    }

    public static String replace(String text, String target, String replacement) {
        requireText(text);
        requireText(target);
        requireText(replacement);
        return text.replace(target, replacement);
    }

    public static String repeat(String text, int times) {
        requireText(text);
        if (times < 0) {
            throw new IllegalArgumentException("Times must be non-negative");
        }
        return text.repeat(times);
    }

    public static List<String> splitWords(String text) {
        requireText(text);
        String stripped = text.strip();
        if (stripped.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(List.of(stripped.split("\\s+")));
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
