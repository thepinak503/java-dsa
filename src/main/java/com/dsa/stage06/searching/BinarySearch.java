package com.dsa.stage06.searching;

public final class BinarySearch {

    private BinarySearch() {
    }

    public static int iterative(int[] array, int target) {
        validate(array);
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == target) {
                return mid;
            }
            if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static int recursive(int[] array, int target) {
        validate(array);
        return recursiveSearch(array, target, 0, array.length - 1);
    }

    private static int recursiveSearch(int[] array, int target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (array[mid] == target) {
            return mid;
        }
        if (array[mid] < target) {
            return recursiveSearch(array, target, mid + 1, high);
        }
        return recursiveSearch(array, target, low, mid - 1);
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }
}
