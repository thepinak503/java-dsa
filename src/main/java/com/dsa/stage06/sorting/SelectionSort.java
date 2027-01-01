package com.dsa.stage06.sorting;

public final class SelectionSort {

    private SelectionSort() {
    }

    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int length = array.length;
        for (int start = 0; start < length - 1; start++) {
            int minimumIndex = start;
            for (int candidate = start + 1; candidate < length; candidate++) {
                if (array[candidate] < array[minimumIndex]) {
                    minimumIndex = candidate;
                }
            }
            if (minimumIndex != start) {
                swap(array, start, minimumIndex);
            }
        }
    }

    private static void swap(int[] array, int first, int second) {
        int temporary = array[first];
        array[first] = array[second];
        array[second] = temporary;
    }
}
