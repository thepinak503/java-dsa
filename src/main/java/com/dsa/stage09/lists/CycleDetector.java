package com.dsa.stage09.lists;

public final class CycleDetector {

    private CycleDetector() {
    }

    public static boolean hasCycle(SinglyLinkedList list) {
        requireList(list);
        return meetingPoint(list) != null;
    }

    public static int findCycleStart(SinglyLinkedList list) {
        requireList(list);
        SinglyLinkedList.Node meeting = meetingPoint(list);
        if (meeting == null) {
            return -1;
        }
        SinglyLinkedList.Node start = list.head();
        int index = 0;
        while (start != meeting) {
            start = start.next;
            meeting = meeting.next;
            index++;
        }
        return index;
    }

    public static int cycleLength(SinglyLinkedList list) {
        requireList(list);
        SinglyLinkedList.Node meeting = meetingPoint(list);
        if (meeting == null) {
            return 0;
        }
        int length = 1;
        SinglyLinkedList.Node current = meeting.next;
        while (current != meeting) {
            current = current.next;
            length++;
        }
        return length;
    }

    private static SinglyLinkedList.Node meetingPoint(SinglyLinkedList list) {
        SinglyLinkedList.Node slow = list.head();
        SinglyLinkedList.Node fast = list.head();
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return slow;
            }
        }
        return null;
    }

    private static void requireList(SinglyLinkedList list) {
        if (list == null) {
            throw new IllegalArgumentException("List must not be null");
        }
    }
}
