package com.dsa.stage04.arrays;

public class ArrayInsertDelete {

    public int[] insertAt(int[] arr, int index, int value) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (index < 0 || index > arr.length) {
            throw new IllegalArgumentException("Insert index out of bounds: " + index);
        }
        int[] result = new int[arr.length + 1];
        for (int i = 0; i < index; i++) {
            result[i] = arr[i];
        }
        result[index] = value;
        for (int i = index; i < arr.length; i++) {
            result[i + 1] = arr[i];
        }
        return result;
    }

    public int[] deleteAt(int[] arr, int index) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (index < 0 || index >= arr.length) {
            throw new IllegalArgumentException("Delete index out of bounds: " + index);
        }
        int[] result = new int[arr.length - 1];
        for (int i = 0; i < index; i++) {
            result[i] = arr[i];
        }
        for (int i = index + 1; i < arr.length; i++) {
            result[i - 1] = arr[i];
        }
        return result;
    }
}
