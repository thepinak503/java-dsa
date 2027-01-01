package com.dsa.stage12.heaps;

public class HeapBuilder {

    public void buildMaxHeap(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int index = values.length / 2 - 1; index >= 0; index--) {
            siftDown(values, index, values.length);
        }
    }

    public int[] buildMaxHeapByRepeatedInsert(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int[] heap = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            heap[i] = values[i];
            siftUp(heap, i);
        }
        return heap;
    }

    private void siftDown(int[] values, int index, int heapSize) {
        int current = index;
        while (true) {
            int left = 2 * current + 1;
            int right = left + 1;
            int largest = current;
            if (left < heapSize && values[left] > values[largest]) {
                largest = left;
            }
            if (right < heapSize && values[right] > values[largest]) {
                largest = right;
            }
            if (largest == current) {
                break;
            }
            swap(values, current, largest);
            current = largest;
        }
    }

    private void siftUp(int[] values, int index) {
        int current = index;
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (values[current] <= values[parent]) {
                break;
            }
            swap(values, current, parent);
            current = parent;
        }
    }

    private void swap(int[] values, int first, int second) {
        int temp = values[first];
        values[first] = values[second];
        values[second] = temp;
    }
}
