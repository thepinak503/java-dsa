package com.dsa.stage12.heaps;

public class MaxHeap {

    private static final int DEFAULT_CAPACITY = 10;
    private int[] elements;
    private int size;

    public MaxHeap() {
        this(DEFAULT_CAPACITY);
    }

    public MaxHeap(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        elements = new int[capacity];
    }

    public void insert(int value) {
        if (size == elements.length) {
            grow();
        }
        elements[size] = value;
        siftUp(size);
        size++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return elements[0];
    }

    public int extractMax() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        int maximum = elements[0];
        size--;
        elements[0] = elements[size];
        siftDown(0);
        return maximum;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (elements[index] <= elements[parent]) {
                break;
            }
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = left + 1;
            int largest = index;
            if (left < size && elements[left] > elements[largest]) {
                largest = left;
            }
            if (right < size && elements[right] > elements[largest]) {
                largest = right;
            }
            if (largest == index) {
                break;
            }
            swap(index, largest);
            index = largest;
        }
    }

    private void grow() {
        int[] copy = new int[elements.length * 2];
        for (int i = 0; i < size; i++) {
            copy[i] = elements[i];
        }
        elements = copy;
    }

    private void swap(int first, int second) {
        int temp = elements[first];
        elements[first] = elements[second];
        elements[second] = temp;
    }
}
