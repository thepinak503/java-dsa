package com.dsa.stage06.searching;

public final class RotatedArraySearch {

    private RotatedArraySearch() {
    }

    public static int search(int[] array, int target) {
        validate(array);
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == target) {
                return mid;
            }
            if (array[low] <= array[mid]) {
                if (target >= array[low] && target < array[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > array[mid] && target <= array[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    public static int findMin(int[] array) {
        validate(array);
        if (array.length == 0) {
            throw new IllegalArgumentException("array must not be empty");
        }
        int low = 0;
        int high = array.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (array[mid] > array[high]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return array[low];
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }
}
