package com.dsa.stage02.stringsbuilder;

public class StringBuilderDemo {
    public static String joinWithHyphen(String[] parts) {
        if (parts == null) {
            throw new IllegalArgumentException("Parts must not be null");
        }
        StringBuilder builder = new StringBuilder();
        for (int index = 0; index < parts.length; index++) {
            if (parts[index] == null) {
                throw new IllegalArgumentException("Parts must not contain null");
            }
            if (index > 0) {
                builder.append('-');
            }
            builder.append(parts[index]);
        }
        return builder.toString();
    }

    public static String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        return new StringBuilder(text).reverse().toString();
    }

    public static String insertAt(String base, int index, String text) {
        if (base == null || text == null) {
            throw new IllegalArgumentException("Base and text must not be null");
        }
        if (index < 0 || index > base.length()) {
            throw new IllegalArgumentException("Index is out of bounds");
        }
        return new StringBuilder(base).insert(index, text).toString();
    }

    public static String deleteRange(String base, int start, int end) {
        if (base == null) {
            throw new IllegalArgumentException("Base must not be null");
        }
        if (start < 0 || end > base.length() || start > end) {
            throw new IllegalArgumentException("Range is out of bounds");
        }
        return new StringBuilder(base).delete(start, end).toString();
    }

    public static String repeatText(String text, int times) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        if (times < 0) {
            throw new IllegalArgumentException("Times must not be negative");
        }
        StringBuilder builder = new StringBuilder();
        for (int index = 0; index < times; index++) {
            builder.append(text);
        }
        return builder.toString();
    }
}
