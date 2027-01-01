package com.dsa.stage20.generics;

import java.util.ArrayList;
import java.util.List;

public final class TypeErasureDemo {

    private TypeErasureDemo() {
    }

    public static boolean listsEraseToSameClass() {
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();
        return strings.getClass() == integers.getClass();
    }

    public static boolean shareRuntimeClass(Object first, Object second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("first and second must not be null");
        }
        return first.getClass().equals(second.getClass());
    }

    public static String runtimeClassName(Object value) {
        if (value == null) {
            throw new IllegalArgumentException("value must not be null");
        }
        return value.getClass().getName();
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static boolean rawListAcceptsHeterogeneousElements() {
        List raw = new ArrayList();
        raw.add("alpha");
        raw.add(42);
        raw.add(3.5);
        return raw.size() == 3;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static String rawListWrongTypeRetrieval() {
        List raw = new ArrayList();
        raw.add(42);
        List<String> typed = raw;
        return typed.get(0);
    }

    public static List<String> parameterizedListPreservesElements() {
        List<String> values = new ArrayList<>();
        values.add("alpha");
        return values;
    }
}
