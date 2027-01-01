package com.dsa.stage12.heaps;

public class HeapSortWithHeap {

    public int[] heapSort(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        MaxHeap heap = new MaxHeap();
        for (int value : values) {
            heap.insert(value);
        }
        int[] sorted = new int[values.length];
        for (int i = values.length - 1; i >= 0; i--) {
            sorted[i] = heap.extractMax();
        }
        return sorted;
    }
}
