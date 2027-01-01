package com.dsa.stage04.arrays;

import java.util.ArrayList;
import java.util.List;

public class ArraySearch {

    public int linearSearch(int[] arr, int target) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndex(int[] arr, int target) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(int[] arr, int target) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        return linearSearch(arr, target) != -1;
    }

    public List<Integer> findAll(int[] arr, int target) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                indices.add(i);
            }
        }
        return indices;
    }
}
