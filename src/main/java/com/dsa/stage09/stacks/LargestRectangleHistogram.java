package com.dsa.stage09.stacks;

public class LargestRectangleHistogram {

    public long largestRectangleArea(int[] heights) {
        if (heights == null) {
            throw new IllegalArgumentException("Heights must not be null");
        }
        for (int height : heights) {
            if (height < 0) {
                throw new IllegalArgumentException("Heights must be non-negative");
            }
        }
        int length = heights.length;
        int[] stack = new int[length + 1];
        int top = 0;
        long best = 0L;
        for (int i = 0; i <= length; i++) {
            int currentHeight = i == length ? 0 : heights[i];
            while (top > 0 && heights[stack[top - 1]] > currentHeight) {
                top--;
                int height = heights[stack[top]];
                int leftBoundary = top == 0 ? 0 : stack[top - 1] + 1;
                long area = (long) height * (i - leftBoundary);
                if (area > best) {
                    best = area;
                }
            }
            stack[top] = i;
            top++;
        }
        return best;
    }
}
