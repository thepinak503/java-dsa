package com.dsa.stage09.lists;

public final class ListMerger {

    private ListMerger() {
    }

    public static SinglyLinkedList mergeTwoSorted(SinglyLinkedList first, SinglyLinkedList second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Lists must not be null");
        }
        SinglyLinkedList merged = new SinglyLinkedList();
        SinglyLinkedList.Node a = first.head();
        SinglyLinkedList.Node b = second.head();
        while (a != null && b != null) {
            if (a.value <= b.value) {
                merged.addLast(a.value);
                a = a.next;
            } else {
                merged.addLast(b.value);
                b = b.next;
            }
        }
        while (a != null) {
            merged.addLast(a.value);
            a = a.next;
        }
        while (b != null) {
            merged.addLast(b.value);
            b = b.next;
        }
        return merged;
    }
}
