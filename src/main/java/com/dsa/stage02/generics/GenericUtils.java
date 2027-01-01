package com.dsa.stage02.generics;

import java.util.List;

public class GenericUtils {
    public static <T extends Comparable<T>> T max(T first, T second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        return first.compareTo(second) >= 0 ? first : second;
    }

    public static <T extends Comparable<T>> T maxOfList(List<T> values) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Values must not be null or empty");
        }
        T best = null;
        for (T value : values) {
            if (value == null) {
                throw new IllegalArgumentException("Values must not contain null");
            }
            if (best == null || value.compareTo(best) > 0) {
                best = value;
            }
        }
        return best;
    }
}
