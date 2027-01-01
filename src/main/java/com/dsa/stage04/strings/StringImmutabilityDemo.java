package com.dsa.stage04.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StringImmutabilityDemo {

    public static String appendWithPlus(String original, String suffix) {
        requireText(original);
        requireText(suffix);
        return original + suffix;
    }

    public static String appendRepeatedWithPlus(String original, String suffix, int times) {
        requireText(original);
        requireText(suffix);
        if (times < 0) {
            throw new IllegalArgumentException("Times must be non-negative");
        }
        String result = original;
        for (int count = 0; count < times; count++) {
            result = result + suffix;
        }
        return result;
    }

    public static String uppercaseCopy(String original) {
        requireText(original);
        return original.toUpperCase(Locale.ROOT);
    }

    public static String replacedCopy(String original, String target, String replacement) {
        requireText(original);
        requireText(target);
        requireText(replacement);
        return original.replace(target, replacement);
    }

    public static List<String> concatenationHistory(String start, List<String> suffixes) {
        requireText(start);
        if (suffixes == null) {
            throw new IllegalArgumentException("Suffixes must not be null");
        }
        List<String> history = new ArrayList<>();
        String current = start;
        history.add(current);
        for (String suffix : suffixes) {
            if (suffix == null) {
                throw new IllegalArgumentException("Suffixes must not contain null");
            }
            current = current + suffix;
            history.add(current);
        }
        return history;
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
