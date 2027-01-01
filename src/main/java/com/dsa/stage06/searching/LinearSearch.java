package com.dsa.stage06.searching;

public final class LinearSearch {

    private LinearSearch() {
    }

    public static int findFirst(int[] array, int target) {
        validate(array);
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int[] findAll(int[] array, int target) {
        validate(array);
        int matches = 0;
        for (int value : array) {
            if (value == target) {
                matches++;
            }
        }
        int[] indices = new int[matches];
        int position = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                indices[position] = i;
                position++;
            }
        }
        return indices;
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }
}
