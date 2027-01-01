package com.dsa.stage06.searching;

public final class QuickSelect {

    private QuickSelect() {
    }

    public static int kthSmallest(int[] array, int k) {
        validate(array, k);
        int[] copy = array.clone();
        return select(copy, k - 1);
    }

    public static int kthLargest(int[] array, int k) {
        validate(array, k);
        int[] copy = array.clone();
        return select(copy, copy.length - k);
    }

    private static int select(int[] values, int targetIndex) {
        int low = 0;
        int high = values.length - 1;
        while (low < high) {
            int pivotIndex = partition(values, low, high);
            if (pivotIndex == targetIndex) {
                return values[pivotIndex];
            }
            if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            } else {
                low = pivotIndex + 1;
            }
        }
        return values[low];
    }

    private static int partition(int[] values, int low, int high) {
        int pivot = values[high];
        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (values[i] < pivot) {
                swap(values, storeIndex, i);
                storeIndex++;
            }
        }
        swap(values, storeIndex, high);
        return storeIndex;
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }

    private static void validate(int[] array, int k) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        if (k < 1 || k > array.length) {
            throw new IllegalArgumentException("k must be between 1 and array length");
        }
    }
}
