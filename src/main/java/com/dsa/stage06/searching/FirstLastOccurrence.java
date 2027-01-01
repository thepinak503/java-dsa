package com.dsa.stage06.searching;

public final class FirstLastOccurrence {

    private FirstLastOccurrence() {
    }

    public static int firstOccurrence(int[] array, int target) {
        validate(array);
        int low = 0;
        int high = array.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == target) {
                result = mid;
                high = mid - 1;
            } else if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    public static int lastOccurrence(int[] array, int target) {
        validate(array);
        int low = 0;
        int high = array.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == target) {
                result = mid;
                low = mid + 1;
            } else if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    public static int countOccurrences(int[] array, int target) {
        validate(array);
        int first = firstOccurrence(array, target);
        if (first == -1) {
            return 0;
        }
        int last = lastOccurrence(array, target);
        return last - first + 1;
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }
}
