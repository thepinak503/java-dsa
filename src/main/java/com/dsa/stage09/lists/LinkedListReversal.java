package com.dsa.stage09.lists;

public final class LinkedListReversal {

    private LinkedListReversal() {
    }

    public static SinglyLinkedList reverseIterative(SinglyLinkedList list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        SinglyLinkedList.Node originalHead = list.head();
        SinglyLinkedList.Node previous = null;
        SinglyLinkedList.Node current = originalHead;
        while (current != null) {
            SinglyLinkedList.Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        list.configure(previous, originalHead, list.size());
        return list;
    }

    public static SinglyLinkedList reverseRecursive(SinglyLinkedList list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        SinglyLinkedList.Node originalHead = list.head();
        if (originalHead == null) {
            return list;
        }
        SinglyLinkedList.Node newHead = reverseNodes(originalHead);
        list.configure(newHead, originalHead, list.size());
        return list;
    }

    private static SinglyLinkedList.Node reverseNodes(SinglyLinkedList.Node node) {
        if (node.next == null) {
            return node;
        }
        SinglyLinkedList.Node newHead = reverseNodes(node.next);
        node.next.next = node;
        node.next = null;
        return newHead;
    }
}
