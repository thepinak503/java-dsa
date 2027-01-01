package com.dsa.stage12.heaps;

import java.util.PriorityQueue;

public class MergeKSortedArrays {

    public int[] merge(int[][] arrays) {
        if (arrays == null) {
            throw new IllegalArgumentException("Arrays must not be null");
        }
        int total = 0;
        for (int[] array : arrays) {
            if (array == null) {
                throw new IllegalArgumentException("Inner array must not be null");
            }
            validateSorted(array);
            total += array.length;
        }
        int[] result = new int[total];
        if (total == 0) {
            return result;
        }
        PriorityQueue<Entry> heap = new PriorityQueue<>();
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                heap.offer(new Entry(arrays[i][0], i, 0));
            }
        }
        int position = 0;
        while (!heap.isEmpty()) {
            Entry current = heap.poll();
            result[position] = current.value;
            position++;
            int nextIndex = current.elementIndex + 1;
            if (nextIndex < arrays[current.arrayIndex].length) {
                heap.offer(new Entry(arrays[current.arrayIndex][nextIndex],
                        current.arrayIndex, nextIndex));
            }
        }
        return result;
    }

    private void validateSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                throw new IllegalArgumentException("Each array must be sorted ascending");
            }
        }
    }

    private static class Entry implements Comparable<Entry> {
        private final int value;
        private final int arrayIndex;
        private final int elementIndex;

        private Entry(int value, int arrayIndex, int elementIndex) {
            this.value = value;
            this.arrayIndex = arrayIndex;
            this.elementIndex = elementIndex;
        }

        @Override
        public int compareTo(Entry other) {
            return Integer.compare(this.value, other.value);
        }
    }
}
