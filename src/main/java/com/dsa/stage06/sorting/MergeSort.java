package com.dsa.stage06.sorting;

public final class MergeSort {

    private MergeSort() {
    }

    public static void sort(int[] array) {
        validate(array);
        if (array.length < 2) {
            return;
        }
        int[] buffer = new int[array.length];
        mergeSort(array, buffer, 0, array.length - 1);
    }

    public static void sortBottomUp(int[] array) {
        validate(array);
        int length = array.length;
        if (length < 2) {
            return;
        }
        int[] buffer = new int[length];
        for (int width = 1; width < length; width *= 2) {
            for (int left = 0; left < length - width; left += 2 * width) {
                int middle = left + width - 1;
                int right = Math.min(left + 2 * width - 1, length - 1);
                merge(array, buffer, left, middle, right);
            }
        }
    }

    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
    }

    private static void mergeSort(int[] array, int[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int middle = left + (right - left) / 2;
        mergeSort(array, buffer, left, middle);
        mergeSort(array, buffer, middle + 1, right);
        merge(array, buffer, left, middle, right);
    }

    private static void merge(int[] array, int[] buffer, int left, int middle, int right) {
        int leftIndex = left;
        int rightIndex = middle + 1;
        int writeIndex = left;
        while (leftIndex <= middle && rightIndex <= right) {
            if (array[leftIndex] <= array[rightIndex]) {
                buffer[writeIndex] = array[leftIndex];
                leftIndex++;
            } else {
                buffer[writeIndex] = array[rightIndex];
                rightIndex++;
            }
            writeIndex++;
        }
        while (leftIndex <= middle) {
            buffer[writeIndex] = array[leftIndex];
            leftIndex++;
            writeIndex++;
        }
        while (rightIndex <= right) {
            buffer[writeIndex] = array[rightIndex];
            rightIndex++;
            writeIndex++;
        }
        for (int index = left; index <= right; index++) {
            array[index] = buffer[index];
        }
    }
}
