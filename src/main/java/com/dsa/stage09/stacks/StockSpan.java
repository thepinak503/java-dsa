package com.dsa.stage09.stacks;

public class StockSpan {

    public int[] calculateSpans(int[] prices) {
        if (prices == null) {
            throw new IllegalArgumentException("Prices must not be null");
        }
        int length = prices.length;
        int[] spans = new int[length];
        int[] stack = new int[length];
        int top = 0;
        for (int i = 0; i < length; i++) {
            while (top > 0 && prices[stack[top - 1]] <= prices[i]) {
                top--;
            }
            spans[i] = top == 0 ? i + 1 : i - stack[top - 1];
            stack[top] = i;
            top++;
        }
        return spans;
    }

    public int[] bruteForceSpans(int[] prices) {
        if (prices == null) {
            throw new IllegalArgumentException("Prices must not be null");
        }
        int length = prices.length;
        int[] spans = new int[length];
        for (int i = 0; i < length; i++) {
            int span = 1;
            int j = i - 1;
            while (j >= 0 && prices[j] <= prices[i]) {
                span++;
                j--;
            }
            spans[i] = span;
        }
        return spans;
    }
}
