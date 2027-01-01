package com.dsa.stage06.sorting;

import java.util.concurrent.ThreadLocalRandom;

public final class QuickSort {

    private QuickSort() {
    }

    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        if (array.length < 2) {
            return;
        }
        quickSort(array, 0, array.length - 1);
    }

    private static void quickSort(int[] array, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(array, low, high);
            int leftSize = pivotIndex - low;
            int rightSize = high - pivotIndex;
            if (leftSize < rightSize) {
                quickSort(array, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                quickSort(array, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    private static int partition(int[] array, int low, int high) {
        int randomIndex = low + ThreadLocalRandom.current().nextInt(high - low + 1);
        swap(array, randomIndex, high);
        int pivot = array[high];
        int boundary = low - 1;
        for (int current = low; current < high; current++) {
            if (array[current] <= pivot) {
                boundary++;
                swap(array, boundary, current);
            }
        }
        swap(array, boundary + 1, high);
        return boundary + 1;
    }

    private static void swap(int[] array, int first, int second) {
        int temporary = array[first];
        array[first] = array[second];
        array[second] = temporary;
    }
}
