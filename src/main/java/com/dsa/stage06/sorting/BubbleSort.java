package com.dsa.stage06.sorting;

public final class BubbleSort {

    private BubbleSort() {
    }

    public static void sort(int[] array) {
        validate(array);
        int length = array.length;
        for (int pass = 0; pass < length - 1; pass++) {
            for (int index = 0; index < length - 1 - pass; index++) {
                if (array[index] > array[index + 1]) {
                    swap(array, index, index + 1);
                }
            }
        }
    }

    public static void sortOptimized(int[] array) {
        validate(array);
        int length = array.length;
        for (int pass = 0; pass < length - 1; pass++) {
            boolean swapped = false;
            for (int index = 0; index < length - 1 - pass; index++) {
                if (array[index] > array[index + 1]) {
                    swap(array, index, index + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }

    private static void swap(int[] array, int first, int second) {
        int temporary = array[first];
        array[first] = array[second];
        array[second] = temporary;
    }
}
