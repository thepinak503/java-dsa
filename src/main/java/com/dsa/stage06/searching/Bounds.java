package com.dsa.stage06.searching;

public final class Bounds {

    private Bounds() {
    }

    public static int lowerBound(int[] array, int target) {
        validate(array);
        int low = 0;
        int high = array.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static int upperBound(int[] array, int target) {
        validate(array);
        int low = 0;
        int high = array.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (array[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }
}
