package com.dsa.stage19.interview;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class StackQueueInterview {
    public static boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') stack.push(c);
            else if (c == ')' && (stack.isEmpty() || stack.pop() != '(')) return false;
            else if (c == ']' && (stack.isEmpty() || stack.pop() != '[')) return false;
            else if (c == '}' && (stack.isEmpty() || stack.pop() != '{')) return false;
        }
        return stack.isEmpty();
    }
    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]) stack.pop();
            res[i] = stack.isEmpty() ? 0 : stack.peek() - i;
            stack.push(i);
        }
        return res;
    }
    public static int evalRpn(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (String t : tokens) {
            if ("+".equals(t)) stack.push(stack.pop() + stack.pop());
            else if ("-".equals(t)) { int b = stack.pop(); stack.push(stack.pop() - b); }
            else if ("*".equals(t)) stack.push(stack.pop() * stack.pop());
            else if ("/".equals(t)) { int b = stack.pop(); stack.push(stack.pop() / b); }
            else stack.push(Integer.parseInt(t));
        }
        return stack.pop();
    }
    public static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) stack.pop();
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }
        return res;
    }
}