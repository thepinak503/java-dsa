package com.dsa.stage09.stacks;

import java.util.ArrayDeque;
import java.util.Deque;

public class JavaStackDemo {

    public int[] reverse(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        Deque<Integer> stack = new ArrayDeque<>();
        for (int value : values) {
            stack.push(value);
        }
        int[] result = new int[values.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = stack.pop();
        }
        return result;
    }

    public boolean isBalanced(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            } else if (current == ')' || current == ']' || current == '}') {
                if (stack.isEmpty() || !matches(stack.pop(), current)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public String decimalToBinary(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        if (number == 0) {
            return "0";
        }
        Deque<Integer> stack = new ArrayDeque<>();
        int remaining = number;
        while (remaining > 0) {
            stack.push(remaining % 2);
            remaining /= 2;
        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    private boolean matches(char opening, char closing) {
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }
}
