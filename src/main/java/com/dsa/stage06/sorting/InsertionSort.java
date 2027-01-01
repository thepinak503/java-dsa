package com.dsa.stage06.sorting;

public final class InsertionSort {

    private InsertionSort() {
    }

    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        for (int index = 1; index < array.length; index++) {
            int current = array[index];
            int position = index - 1;
            while (position >= 0 && array[position] > current) {
                array[position + 1] = array[position];
                position--;
            }
            array[position + 1] = current;
        }
    }
}
