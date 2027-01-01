package com.dsa.stage09.lists;

public final class NthNodeRemover {

    private NthNodeRemover() {
    }

    public static int removeNthFromEnd(SinglyLinkedList list, int n) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        int size = list.size();
        if (n < 1 || n > size) {
            throw new IllegalArgumentException("Invalid n: " + n);
        }
        SinglyLinkedList.Node dummy = new SinglyLinkedList.Node(0);
        dummy.next = list.head();
        SinglyLinkedList.Node right = dummy;
        for (int i = 0; i <= n; i++) {
            right = right.next;
        }
        SinglyLinkedList.Node left = dummy;
        while (right != null) {
            right = right.next;
            left = left.next;
        }
        SinglyLinkedList.Node removed = left.next;
        left.next = removed.next;
        SinglyLinkedList.Node newHead = dummy.next;
        SinglyLinkedList.Node oldTail = list.tail();
        SinglyLinkedList.Node newTail;
        if (removed == oldTail) {
            newTail = left == dummy ? null : left;
        } else {
            newTail = oldTail;
        }
        list.configure(newHead, newTail, size - 1);
        return removed.value;
    }
}
