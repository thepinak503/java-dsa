package com.dsa.stage06.sorting;

public final class CountingSort {

    private CountingSort() {
    }

    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int length = array.length;
        if (length == 0) {
            return;
        }
        int maximum = 0;
        for (int value : array) {
            if (value < 0) {
                throw new IllegalArgumentException("counting sort requires non-negative values");
            }
            if (value > maximum) {
                maximum = value;
            }
        }
        if (maximum == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("maximum value is too large to count");
        }
        int[] positions = new int[maximum + 1];
        for (int value : array) {
            positions[value]++;
        }
        int runningTotal = 0;
        for (int key = 0; key < positions.length; key++) {
            int count = positions[key];
            positions[key] = runningTotal;
            runningTotal += count;
        }
        int[] output = new int[length];
        for (int value : array) {
            output[positions[value]] = value;
            positions[value]++;
        }
        System.arraycopy(output, 0, array, 0, length);
    }
}
