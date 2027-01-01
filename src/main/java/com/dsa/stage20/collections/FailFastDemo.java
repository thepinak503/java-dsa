package com.dsa.stage20.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final class FailFastDemo {

    private FailFastDemo() {
    }

    public static void removeDuringIteration(List<String> items, String target) {
        requireList(items);
        if (target == null) {
            throw new IllegalArgumentException("target must not be null");
        }
        for (String item : items) {
            if (Objects.equals(item, target)) {
                items.remove(item);
            }
        }
    }

    public static void addDuringIteration(List<String> items, String target, String valueToAdd) {
        requireList(items);
        if (target == null) {
            throw new IllegalArgumentException("target must not be null");
        }
        if (valueToAdd == null) {
            throw new IllegalArgumentException("valueToAdd must not be null");
        }
        Iterator<String> iterator = items.iterator();
        while (iterator.hasNext()) {
            String current = iterator.next();
            if (Objects.equals(current, target)) {
                items.add(valueToAdd);
            }
        }
    }

    public static List<String> removeWithIterator(List<String> items, String target) {
        requireList(items);
        if (target == null) {
            throw new IllegalArgumentException("target must not be null");
        }
        List<String> result = new ArrayList<>(items);
        Iterator<String> iterator = result.iterator();
        while (iterator.hasNext()) {
            if (Objects.equals(iterator.next(), target)) {
                iterator.remove();
            }
        }
        return result;
    }

    public static List<String> removeAllWithRemoveIf(List<String> items, String target) {
        requireList(items);
        if (target == null) {
            throw new IllegalArgumentException("target must not be null");
        }
        List<String> result = new ArrayList<>(items);
        result.removeIf(item -> Objects.equals(item, target));
        return result;
    }

    private static void requireList(List<String> items) {
        if (items == null) {
            throw new IllegalArgumentException("items must not be null");
        }
    }
}
