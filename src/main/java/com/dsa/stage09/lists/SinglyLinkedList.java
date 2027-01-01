package com.dsa.stage09.lists;

import java.util.ArrayList;

public final class SinglyLinkedList {

    public static final class Node {

        public final int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void insertAt(int index, int value) {
        if (index < 0 || index > size) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }
        Node previous = nodeAt(index - 1);
        Node node = new Node(value);
        node.next = previous.next;
        previous.next = node;
        size++;
    }

    public boolean deleteValue(int value) {
        if (head == null) {
            return false;
        }
        if (head.value == value) {
            head = head.next;
            size--;
            if (head == null) {
                tail = null;
            }
            return true;
        }
        Node previous = head;
        while (previous.next != null && previous.next.value != value) {
            previous = previous.next;
        }
        if (previous.next == null) {
            return false;
        }
        Node removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) {
            tail = previous;
        }
        size--;
        return true;
    }

    public int deleteAt(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        if (index == 0) {
            int value = head.value;
            head = head.next;
            size--;
            if (head == null) {
                tail = null;
            }
            return value;
        }
        Node previous = nodeAt(index - 1);
        Node removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) {
            tail = previous;
        }
        size--;
        return removed.value;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        return nodeAt(index).value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(int value) {
        Node current = head;
        while (current != null) {
            if (current.value == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public ArrayList<Integer> toArrayList() {
        ArrayList<Integer> values = new ArrayList<>(size);
        Node current = head;
        while (current != null) {
            values.add(current.value);
            current = current.next;
        }
        return values;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    Node head() {
        return head;
    }

    Node tail() {
        return tail;
    }

    void configure(Node newHead, Node newTail, int newSize) {
        head = newHead;
        tail = newTail;
        size = newSize;
    }

    void createCycle(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Cycle index out of bounds: " + index);
        }
        tail.next = nodeAt(index);
    }

    private Node nodeAt(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }
}
