package com.dsa.stage09.stacks;

import java.util.NoSuchElementException;

public class ArrayStack {

    private static final int INITIAL_CAPACITY = 8;

    private int[] data;
    private int size;

    public ArrayStack() {
        data = new int[INITIAL_CAPACITY];
    }

    public void push(int value) {
        if (size == data.length) {
            resize(data.length * 2);
        }
        data[size] = value;
        size++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        size--;
        return data[size];
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return data[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void resize(int newCapacity) {
        int[] copy = new int[newCapacity];
        System.arraycopy(data, 0, copy, 0, size);
        data = copy;
    }
}
