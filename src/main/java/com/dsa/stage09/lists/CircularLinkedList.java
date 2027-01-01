package com.dsa.stage09.lists;

import java.util.ArrayList;

public final class CircularLinkedList {

    public static final class Node {

        public final int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node tail;
    private int size;

    public void add(int value) {
        Node node = new Node(value);
        if (tail == null) {
            node.next = node;
            tail = node;
        } else {
            node.next = tail.next;
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public boolean delete(int value) {
        if (tail == null) {
            return false;
        }
        Node previous = tail;
        Node current = tail.next;
        for (int visited = 0; visited < size; visited++) {
            if (current.value == value) {
                if (size == 1) {
                    tail = null;
                } else {
                    previous.next = current.next;
                    if (current == tail) {
                        tail = previous;
                    }
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public boolean contains(int value) {
        if (tail == null) {
            return false;
        }
        Node current = tail.next;
        for (int visited = 0; visited < size; visited++) {
            if (current.value == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public ArrayList<Integer> toList() {
        ArrayList<Integer> values = new ArrayList<>(size);
        if (tail == null) {
            return values;
        }
        Node head = tail.next;
        Node current = head;
        do {
            values.add(current.value);
            current = current.next;
        } while (current != head);
        return values;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        tail = null;
        size = 0;
    }
}
