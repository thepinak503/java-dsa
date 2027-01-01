package com.dsa.stage07.recursion;

public class RecursiveSearch {
    public static int binarySearchRecursive(int[] arr, int target) {
        return binarySearchHelper(arr, target, 0, arr.length - 1);
    }
    private static int binarySearchHelper(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        return arr[mid] > target ? binarySearchHelper(arr, target, low, mid - 1)
                                 : binarySearchHelper(arr, target, mid + 1, high);
    }
    public static int linearSearchRecursive(int[] arr, int target) {
        return linearSearchHelper(arr, target, 0);
    }
    private static int linearSearchHelper(int[] arr, int target, int i) {
        if (i >= arr.length) return -1;
        return arr[i] == target ? i : linearSearchHelper(arr, target, i + 1);
    }
}