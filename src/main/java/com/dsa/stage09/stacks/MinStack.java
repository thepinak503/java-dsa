package com.dsa.stage09.stacks;

import java.util.NoSuchElementException;

public class MinStack {

    private final ArrayStack values = new ArrayStack();
    private final ArrayStack minimums = new ArrayStack();

    public void push(int value) {
        values.push(value);
        if (minimums.isEmpty() || value <= minimums.peek()) {
            minimums.push(value);
        } else {
            minimums.push(minimums.peek());
        }
    }

    public int pop() {
        if (values.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        minimums.pop();
        return values.pop();
    }

    public int top() {
        if (values.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return values.peek();
    }

    public int getMin() {
        if (minimums.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return minimums.peek();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public int size() {
        return values.size();
    }
}
