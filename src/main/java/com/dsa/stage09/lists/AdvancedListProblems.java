package com.dsa.stage09.lists;

public final class AdvancedListProblems {

    private AdvancedListProblems() {
    }

    public static void oddEvenReorder(SinglyLinkedList list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        if (list.isEmpty()) {
            return;
        }
        SinglyLinkedList.Node odd = list.head();
        SinglyLinkedList.Node even = odd.next;
        SinglyLinkedList.Node evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
    }

    public static SinglyLinkedList addTwoNumbers(SinglyLinkedList first, SinglyLinkedList second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Lists must not be null");
        }
        SinglyLinkedList result = new SinglyLinkedList();
        SinglyLinkedList.Node a = first.head();
        SinglyLinkedList.Node b = second.head();
        int carry = 0;
        while (a != null || b != null || carry != 0) {
            int sum = carry;
            if (a != null) {
                validateDigit(a.value);
                sum += a.value;
                a = a.next;
            }
            if (b != null) {
                validateDigit(b.value);
                sum += b.value;
                b = b.next;
            }
            result.addLast(sum % 10);
            carry = sum / 10;
        }
        return result;
    }

    public static void rotateRight(SinglyLinkedList list, int k) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        if (k < 0) {
            throw new IllegalArgumentException("Rotation count must not be negative: " + k);
        }
        int size = list.size();
        if (size <= 1) {
            return;
        }
        int shift = k % size;
        if (shift == 0) {
            return;
        }
        SinglyLinkedList.Node oldTail = list.tail();
        SinglyLinkedList.Node newTail = list.head();
        for (int i = 0; i < size - shift - 1; i++) {
            newTail = newTail.next;
        }
        SinglyLinkedList.Node newHead = newTail.next;
        newTail.next = null;
        oldTail.next = list.head();
        list.configure(newHead, oldTail, size);
    }

    private static void validateDigit(int digit) {
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException("Digit must be between 0 and 9: " + digit);
        }
    }
}
