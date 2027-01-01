package com.dsa.stage09.lists;

public final class ListIntersection {

    private ListIntersection() {
    }

    public static SinglyLinkedList.Node findIntersectionNode(SinglyLinkedList first, SinglyLinkedList second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Lists must not be null");
        }
        SinglyLinkedList.Node a = first.head();
        SinglyLinkedList.Node b = second.head();
        int difference = first.size() - second.size();
        if (difference > 0) {
            for (int i = 0; i < difference; i++) {
                a = a.next;
            }
        } else {
            for (int i = 0; i < -difference; i++) {
                b = b.next;
            }
        }
        while (a != null && b != null) {
            if (a == b) {
                return a;
            }
            a = a.next;
            b = b.next;
        }
        return null;
    }
}
