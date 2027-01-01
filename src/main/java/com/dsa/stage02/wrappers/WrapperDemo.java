package com.dsa.stage02.wrappers;

public class WrapperDemo {
    public static Integer box(int value) {
        return value;
    }

    public static int unbox(Integer value) {
        return value;
    }

    public static int sum(Integer first, Integer second) {
        return first + second;
    }

    public static boolean sameCachedReference(int first, int second) {
        return Integer.valueOf(first) == Integer.valueOf(second);
    }

    public static int parseInteger(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        return Integer.parseInt(text.trim());
    }

    public static String toBinary(int value) {
        return Integer.toBinaryString(value);
    }

    public static Integer max(Integer first, Integer second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        return Math.max(first, second);
    }

    public static String describe(Integer value) {
        if (value == null) {
            return "missing";
        }
        return "value=" + value;
    }
}
