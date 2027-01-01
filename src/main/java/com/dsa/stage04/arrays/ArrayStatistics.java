package com.dsa.stage04.arrays;

public class ArrayStatistics {

    public int max(int[] arr) {
        validateNotEmpty(arr);
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }

    public int min(int[] arr) {
        validateNotEmpty(arr);
        int smallest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        return smallest;
    }

    public int secondLargest(int[] arr) {
        validateNotEmpty(arr);
        long largest = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for (int value : arr) {
            if (value > largest) {
                second = largest;
                largest = value;
            } else if (value < largest && value > second) {
                second = value;
            }
        }
        if (second == Long.MIN_VALUE) {
            throw new IllegalArgumentException("No second largest distinct value");
        }
        return (int) second;
    }

    public int secondSmallest(int[] arr) {
        validateNotEmpty(arr);
        long smallest = Long.MAX_VALUE;
        long second = Long.MAX_VALUE;
        for (int value : arr) {
            if (value < smallest) {
                second = smallest;
                smallest = value;
            } else if (value > smallest && value < second) {
                second = value;
            }
        }
        if (second == Long.MAX_VALUE) {
            throw new IllegalArgumentException("No second smallest distinct value");
        }
        return (int) second;
    }

    private void validateNotEmpty(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
    }
}
