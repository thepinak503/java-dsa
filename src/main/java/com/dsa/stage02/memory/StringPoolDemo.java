package com.dsa.stage02.memory;

public class StringPoolDemo {
    public static boolean literalsShareReference() {
        String first = "hello";
        String second = "hello";
        return first == second;
    }

    public static boolean literalAndNewDiffer() {
        String literal = "hello";
        String created = new String("hello");
        return literal == created;
    }

    public static boolean literalAndNewAreEqual() {
        String literal = "hello";
        String created = new String("hello");
        return literal.equals(created);
    }

    public static boolean internedShareReference() {
        String created = new String("hello");
        String interned = created.intern();
        String literal = "hello";
        return interned == literal;
    }

    public static boolean runtimeConcatenationIsNotShared() {
        String left = "hel";
        String right = "lo";
        String combined = left + right;
        return combined == "hello";
    }

    public static String copyWithNew(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Value must not be null");
        }
        return new String(value);
    }
}
