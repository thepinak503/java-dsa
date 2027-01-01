package com.dsa.stage09.lists;

import java.util.ArrayList;

public final class DoublyLinkedList {

    public static final class Node {

        public final int value;
        Node prev;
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
        if (head == null) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void addAt(int index, int value) {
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
        Node current = nodeAt(index);
        Node previous = current.prev;
        Node node = new Node(value);
        node.prev = previous;
        node.next = current;
        previous.next = node;
        current.prev = node;
        size++;
    }

    public boolean remove(int value) {
        Node current = head;
        while (current != null) {
            if (current.value == value) {
                unlink(current);
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        Node node = nodeAt(index);
        unlink(node);
        return node.value;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }
        return nodeAt(index).value;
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

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    public ArrayList<Integer> toForwardList() {
        ArrayList<Integer> values = new ArrayList<>(size);
        Node current = head;
        while (current != null) {
            values.add(current.value);
            current = current.next;
        }
        return values;
    }

    public ArrayList<Integer> toBackwardList() {
        ArrayList<Integer> values = new ArrayList<>(size);
        Node current = tail;
        while (current != null) {
            values.add(current.value);
            current = current.prev;
        }
        return values;
    }

    private void unlink(Node node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
        node.prev = null;
        node.next = null;
        size--;
    }

    private Node nodeAt(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }
}
