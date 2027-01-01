package com.dsa.stage09.lists;

public final class ListPalindrome {

    private ListPalindrome() {
    }

    public static boolean isPalindrome(SinglyLinkedList list) {
        return isPalindrome(list, true);
    }

    public static boolean isPalindrome(SinglyLinkedList list, boolean restore) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
        int size = list.size();
        if (size <= 1) {
            return true;
        }
        SinglyLinkedList.Node originalHead = list.head();
        SinglyLinkedList.Node originalTail = list.tail();
        SinglyLinkedList.Node firstHalfEnd = findFirstHalfEnd(originalHead);
        SinglyLinkedList.Node secondHalf = firstHalfEnd.next;
        SinglyLinkedList.Node reversedSecondHalf = reverseNodes(secondHalf);
        firstHalfEnd.next = reversedSecondHalf;

        boolean palindrome = true;
        SinglyLinkedList.Node forward = originalHead;
        SinglyLinkedList.Node backward = reversedSecondHalf;
        int halfLength = size / 2;
        for (int i = 0; i < halfLength; i++) {
            if (forward.value != backward.value) {
                palindrome = false;
                break;
            }
            forward = forward.next;
            backward = backward.next;
        }

        if (restore) {
            SinglyLinkedList.Node restoredSecondHalf = reverseNodes(reversedSecondHalf);
            firstHalfEnd.next = restoredSecondHalf;
            list.configure(originalHead, originalTail, size);
        } else {
            list.configure(originalHead, secondHalf, size);
        }
        return palindrome;
    }

    private static SinglyLinkedList.Node findFirstHalfEnd(SinglyLinkedList.Node head) {
        SinglyLinkedList.Node slow = head;
        SinglyLinkedList.Node fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private static SinglyLinkedList.Node reverseNodes(SinglyLinkedList.Node head) {
        SinglyLinkedList.Node previous = null;
        SinglyLinkedList.Node current = head;
        while (current != null) {
            SinglyLinkedList.Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
