package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayInsertDeleteTest {

    private final ArrayInsertDelete editor = new ArrayInsertDelete();

    @Test
    void insertAtBeginningMiddleAndEnd() {
        int[] arr = {10, 20, 30};
        assertArrayEquals(new int[]{5, 10, 20, 30}, editor.insertAt(arr, 0, 5));
        assertArrayEquals(new int[]{10, 20, 99, 30}, editor.insertAt(arr, 2, 99));
        assertArrayEquals(new int[]{10, 20, 30, 40}, editor.insertAt(arr, 3, 40));
        assertArrayEquals(new int[]{10, 20, 30}, arr);
    }

    @Test
    void insertIntoEmptyAndSingleElementArrays() {
        assertArrayEquals(new int[]{1}, editor.insertAt(new int[0], 0, 1));
        assertArrayEquals(new int[]{1, 2}, editor.insertAt(new int[]{1}, 1, 2));
        assertArrayEquals(new int[]{0, 1, 1}, editor.insertAt(new int[]{1, 1}, 0, 0));
    }

    @Test
    void insertRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> editor.insertAt(null, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> editor.insertAt(new int[]{1, 2}, -1, 3));
        assertThrows(IllegalArgumentException.class, () -> editor.insertAt(new int[]{1, 2}, 3, 3));
        assertThrows(IllegalArgumentException.class, () -> editor.insertAt(new int[0], 1, 3));
    }

    @Test
    void deleteAtBeginningMiddleAndEnd() {
        int[] arr = {10, 20, 30, 40};
        assertArrayEquals(new int[]{20, 30, 40}, editor.deleteAt(arr, 0));
        assertArrayEquals(new int[]{10, 30, 40}, editor.deleteAt(arr, 1));
        assertArrayEquals(new int[]{10, 20, 30}, editor.deleteAt(arr, 3));
        assertArrayEquals(new int[]{10, 20, 30, 40}, arr);
    }

    @Test
    void deleteFromSingleElementAndDuplicateValues() {
        assertArrayEquals(new int[0], editor.deleteAt(new int[]{5}, 0));
        assertArrayEquals(new int[]{2, 2}, editor.deleteAt(new int[]{2, 2, 2}, 1));
        assertArrayEquals(new int[]{-1, 0}, editor.deleteAt(new int[]{-1, -5, 0}, 1));
    }

    @Test
    void deleteRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> editor.deleteAt(null, 0));
        assertThrows(IllegalArgumentException.class, () -> editor.deleteAt(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> editor.deleteAt(new int[]{1, 2}, -1));
        assertThrows(IllegalArgumentException.class, () -> editor.deleteAt(new int[]{1, 2}, 2));
    }
}
