package com.dsa.stage09.stacks;

public class NextGreaterSmaller {

    public int[] nextGreaterElement(int[] arr) {
        validate(arr);
        int length = arr.length;
        int[] result = new int[length];
        int[] stack = new int[length];
        int top = 0;
        for (int i = length - 1; i >= 0; i--) {
            while (top > 0 && arr[stack[top - 1]] <= arr[i]) {
                top--;
            }
            result[i] = top == 0 ? -1 : arr[stack[top - 1]];
            stack[top] = i;
            top++;
        }
        return result;
    }

    public int[] nextSmallerElement(int[] arr) {
        validate(arr);
        int length = arr.length;
        int[] result = new int[length];
        int[] stack = new int[length];
        int top = 0;
        for (int i = length - 1; i >= 0; i--) {
            while (top > 0 && arr[stack[top - 1]] >= arr[i]) {
                top--;
            }
            result[i] = top == 0 ? -1 : arr[stack[top - 1]];
            stack[top] = i;
            top++;
        }
        return result;
    }

    public int[] previousSmallerElement(int[] arr) {
        validate(arr);
        int length = arr.length;
        int[] result = new int[length];
        int[] stack = new int[length];
        int top = 0;
        for (int i = 0; i < length; i++) {
            while (top > 0 && arr[stack[top - 1]] >= arr[i]) {
                top--;
            }
            result[i] = top == 0 ? -1 : arr[stack[top - 1]];
            stack[top] = i;
            top++;
        }
        return result;
    }

    private void validate(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
    }
}
