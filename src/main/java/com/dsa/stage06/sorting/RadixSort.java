package com.dsa.stage06.sorting;

public final class RadixSort {

    private static final int BASE = 10;

    private RadixSort() {
    }

    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int maximum = 0;
        for (int value : array) {
            if (value < 0) {
                throw new IllegalArgumentException("radix sort requires non-negative values");
            }
            if (value > maximum) {
                maximum = value;
            }
        }
        if (array.length < 2) {
            return;
        }
        int[] output = new int[array.length];
        for (long place = 1; maximum / place > 0; place *= BASE) {
            countSortByDigit(array, output, place);
            System.arraycopy(output, 0, array, 0, array.length);
        }
    }

    private static void countSortByDigit(int[] array, int[] output, long place) {
        int[] counts = new int[BASE];
        for (int value : array) {
            int digit = (int) ((value / place) % BASE);
            counts[digit]++;
        }
        int runningTotal = 0;
        for (int digit = 0; digit < BASE; digit++) {
            int count = counts[digit];
            counts[digit] = runningTotal;
            runningTotal += count;
        }
        for (int value : array) {
            int digit = (int) ((value / place) % BASE);
            output[counts[digit]] = value;
            counts[digit]++;
        }
    }
}
