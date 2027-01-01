package com.dsa.stage09.stacks;

public class ParenthesesMatcher {

    public boolean isValid(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        ArrayStack stack = new ArrayStack();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            } else if (current == ')' || current == ']' || current == '}') {
                if (stack.isEmpty() || stack.pop() != openingFor(current)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public int minAddToMakeValid(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        int open = 0;
        int additions = 0;
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current == '(') {
                open++;
            } else if (current == ')') {
                if (open > 0) {
                    open--;
                } else {
                    additions++;
                }
            } else {
                throw new IllegalArgumentException("Only parentheses are allowed");
            }
        }
        return additions + open;
    }

    public int longestValidParentheses(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current != '(' && current != ')') {
                throw new IllegalArgumentException("Only parentheses are allowed");
            }
        }
        int[] stack = new int[s.length() + 1];
        int top = 0;
        stack[top] = -1;
        top++;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack[top] = i;
                top++;
            } else {
                top--;
                if (top == 0) {
                    stack[top] = i;
                    top++;
                } else {
                    best = Math.max(best, i - stack[top - 1]);
                }
            }
        }
        return best;
    }

    private int openingFor(char closing) {
        if (closing == ')') {
            return '(';
        }
        if (closing == ']') {
            return '[';
        }
        return '{';
    }
}
