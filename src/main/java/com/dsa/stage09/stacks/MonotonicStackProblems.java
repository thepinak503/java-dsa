package com.dsa.stage09.stacks;

public class MonotonicStackProblems {

    public int[] dailyTemperatures(int[] temperatures) {
        if (temperatures == null) {
            throw new IllegalArgumentException("Temperatures must not be null");
        }
        int length = temperatures.length;
        int[] result = new int[length];
        int[] stack = new int[length];
        int top = 0;
        for (int i = 0; i < length; i++) {
            while (top > 0 && temperatures[stack[top - 1]] < temperatures[i]) {
                top--;
                int index = stack[top];
                result[index] = i - index;
            }
            stack[top] = i;
            top++;
        }
        return result;
    }

    public int trappingRainWater(int[] height) {
        if (height == null) {
            throw new IllegalArgumentException("Heights must not be null");
        }
        for (int value : height) {
            if (value < 0) {
                throw new IllegalArgumentException("Heights must be non-negative");
            }
        }
        int length = height.length;
        int[] stack = new int[length];
        int top = 0;
        long water = 0L;
        for (int i = 0; i < length; i++) {
            while (top > 0 && height[stack[top - 1]] < height[i]) {
                top--;
                int bottomIndex = stack[top];
                if (top == 0) {
                    break;
                }
                int leftIndex = stack[top - 1];
                int boundedHeight = Math.min(height[leftIndex], height[i]) - height[bottomIndex];
                water += (long) boundedHeight * (i - leftIndex - 1);
            }
            stack[top] = i;
            top++;
        }
        return (int) water;
    }
}
