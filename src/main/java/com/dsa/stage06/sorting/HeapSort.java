package com.dsa.stage06.sorting;

public final class HeapSort {

    private HeapSort() {
    }

    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int length = array.length;
        for (int index = length / 2 - 1; index >= 0; index--) {
            siftDown(array, index, length);
        }
        for (int end = length - 1; end > 0; end--) {
            swap(array, 0, end);
            siftDown(array, 0, end);
        }
    }

    private static void siftDown(int[] array, int index, int heapSize) {
        int current = index;
        while (true) {
            int leftChild = 2 * current + 1;
            int rightChild = leftChild + 1;
            int largest = current;
            if (leftChild < heapSize && array[leftChild] > array[largest]) {
                largest = leftChild;
            }
            if (rightChild < heapSize && array[rightChild] > array[largest]) {
                largest = rightChild;
            }
            if (largest == current) {
                return;
            }
            swap(array, current, largest);
            current = largest;
        }
    }

    private static void swap(int[] array, int first, int second) {
        int temporary = array[first];
        array[first] = array[second];
        array[second] = temporary;
    }
}
