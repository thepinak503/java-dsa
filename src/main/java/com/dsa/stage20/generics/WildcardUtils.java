package com.dsa.stage20.generics;

import java.util.Collection;
import java.util.List;

public final class WildcardUtils {

    private WildcardUtils() {
    }

    public static <T> void copy(List<? super T> dest, List<? extends T> src) {
        if (dest == null || src == null) {
            throw new IllegalArgumentException("dest and src must not be null");
        }
        if (dest == src) {
            throw new IllegalArgumentException("dest and src must not be the same list");
        }
        for (T item : src) {
            dest.add(item);
        }
    }

    public static double sumOfNumbers(List<? extends Number> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers must not be null");
        }
        double sum = 0.0;
        for (Number number : numbers) {
            if (number == null) {
                throw new IllegalArgumentException("numbers must not contain null");
            }
            sum += number.doubleValue();
        }
        return sum;
    }

    public static <T> void addAll(List<? super T> destination, Collection<? extends T> source) {
        if (destination == null || source == null) {
            throw new IllegalArgumentException("destination and source must not be null");
        }
        if (destination == source) {
            throw new IllegalArgumentException("destination and source must not be the same collection");
        }
        for (T item : source) {
            destination.add(item);
        }
    }
}
