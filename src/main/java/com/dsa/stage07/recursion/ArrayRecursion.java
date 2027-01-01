package com.dsa.stage07.recursion;

public class ArrayRecursion {
    public static int sum(int[] arr) {
        return sumHelper(arr, arr.length - 1);
    }
    private static int sumHelper(int[] arr, int i) {
        if (i < 0) return 0;
        return arr[i] + sumHelper(arr, i - 1);
    }
    public static int max(int[] arr) {
        return maxHelper(arr, arr.length - 1, Integer.MIN_VALUE);
    }
    private static int maxHelper(int[] arr, int i, int currentMax) {
        if (i < 0) return currentMax;
        return maxHelper(arr, i - 1, Math.max(currentMax, arr[i]));
    }
    public static boolean isSorted(int[] arr) {
        return isSortedHelper(arr, 1);
    }
    private static boolean isSortedHelper(int[] arr, int i) {
        if (i >= arr.length) return true;
        return arr[i - 1] <= arr[i] && isSortedHelper(arr, i + 1);
    }
    public static void reverseInPlace(int[] arr) {
        reverseHelper(arr, 0, arr.length - 1);
    }
    private static void reverseHelper(int[] arr, int left, int right) {
        if (left >= right) return;
        int tmp = arr[left];
        arr[left] = arr[right];
        arr[right] = tmp;
        reverseHelper(arr, left + 1, right - 1);
    }
    public static boolean contains(int[] arr, int target) {
        return containsHelper(arr, 0, target);
    }
    private static boolean containsHelper(int[] arr, int i, int target) {
        if (i >= arr.length) return false;
        return arr[i] == target || containsHelper(arr, i + 1, target);
    }
}