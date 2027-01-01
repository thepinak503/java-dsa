package com.dsa.stage09.lists;

import java.util.NoSuchElementException;

public final class MiddleFinder {

    private MiddleFinder() {
    }

    public static int middleNode(SinglyLinkedList list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        SinglyLinkedList.Node slow = list.head();
        SinglyLinkedList.Node fast = list.head();
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.value;
    }

    public static int[] middleValues(SinglyLinkedList list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        SinglyLinkedList.Node slow = list.head();
        SinglyLinkedList.Node fast = list.head();
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (list.size() % 2 == 0) {
            return new int[] {slow.value, slow.next.value};
        }
        return new int[] {slow.value};
    }
}
