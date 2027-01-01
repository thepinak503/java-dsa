package com.dsa.stage04.arrays;

public class DifferenceArray {

    public int[] rangeAddUpdates(int[] arr, int[][] updates) {
        if (arr == null || updates == null) {
            throw new IllegalArgumentException("Array and updates must not be null");
        }
        int n = arr.length;
        int[] difference = new int[n + 1];
        for (int[] update : updates) {
            if (update == null || update.length != 3) {
                throw new IllegalArgumentException("Each update must have three values");
            }
            int left = update[0];
            int right = update[1];
            int delta = update[2];
            if (left < 0 || right >= n || left > right) {
                throw new IllegalArgumentException("Update range out of bounds");
            }
            difference[left] += delta;
            difference[right + 1] -= delta;
        }
        int[] result = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += difference[i];
            result[i] = arr[i] + running;
        }
        return result;
    }
}
