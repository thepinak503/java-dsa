package com.dsa.stage04.arrays;

public class ArrayRotation {

    public void reverseInPlace(int[] arr, int left, int right) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (left < 0 || right < 0 || left >= arr.length || right >= arr.length) {
            throw new IllegalArgumentException("Range out of bounds");
        }
        int low = left;
        int high = right;
        while (low < high) {
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }
    }

    public int[] rotateLeftBrute(int[] arr, int positions) {
        validateRotationInput(arr, positions);
        int n = arr.length;
        if (n == 0) {
            return new int[0];
        }
        int shift = positions % n;
        int[] result = copyOf(arr);
        for (int step = 0; step < shift; step++) {
            int first = result[0];
            for (int i = 0; i < n - 1; i++) {
                result[i] = result[i + 1];
            }
            result[n - 1] = first;
        }
        return result;
    }

    public int[] rotateLeft(int[] arr, int positions) {
        validateRotationInput(arr, positions);
        int n = arr.length;
        if (n == 0) {
            return new int[0];
        }
        int shift = positions % n;
        int[] result = copyOf(arr);
        if (shift == 0) {
            return result;
        }
        reverseInPlace(result, 0, shift - 1);
        reverseInPlace(result, shift, n - 1);
        reverseInPlace(result, 0, n - 1);
        return result;
    }

    public int[] rotateRight(int[] arr, int positions) {
        validateRotationInput(arr, positions);
        int n = arr.length;
        if (n == 0) {
            return new int[0];
        }
        int shift = positions % n;
        int[] result = copyOf(arr);
        if (shift == 0) {
            return result;
        }
        reverseInPlace(result, 0, n - 1);
        reverseInPlace(result, 0, shift - 1);
        reverseInPlace(result, shift, n - 1);
        return result;
    }

    private void validateRotationInput(int[] arr, int positions) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (positions < 0) {
            throw new IllegalArgumentException("Positions must not be negative: " + positions);
        }
    }

    private int[] copyOf(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        return copy;
    }
}
