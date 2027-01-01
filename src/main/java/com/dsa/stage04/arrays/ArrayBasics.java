package com.dsa.stage04.arrays;

import java.util.ArrayList;
import java.util.List;

public class ArrayBasics {

    public List<Integer> traverse(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        List<Integer> values = new ArrayList<>(arr.length);
        for (int value : arr) {
            values.add(value);
        }
        return values;
    }

    public long sum(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        long total = 0L;
        for (int value : arr) {
            total += value;
        }
        return total;
    }

    public int[] updateCopy(int[] arr, int index, int newValue) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (index < 0 || index >= arr.length) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        copy[index] = newValue;
        return copy;
    }
}
