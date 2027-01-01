package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayBasicsTest {

    private final ArrayBasics basics = new ArrayBasics();

    @Test
    void traverseReturnsElementsInOrder() {
        assertEquals(List.of(4, -2, 9, 4), basics.traverse(new int[]{4, -2, 9, 4}));
    }

    @Test
    void traverseHandlesEmptyAndSingleElementArrays() {
        assertTrue(basics.traverse(new int[0]).isEmpty());
        assertEquals(List.of(7), basics.traverse(new int[]{7}));
    }

    @Test
    void traverseRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> basics.traverse(null));
    }

    @Test
    void sumHandlesNormalNegativeAndEmptyArrays() {
        assertEquals(0L, basics.sum(new int[0]));
        assertEquals(15L, basics.sum(new int[]{1, 2, 3, 4, 5}));
        assertEquals(-6L, basics.sum(new int[]{-1, -2, -3}));
        assertEquals(3L, basics.sum(new int[]{10, -7}));
    }

    @Test
    void sumDoesNotOverflowIntRange() {
        assertEquals(4294967294L, basics.sum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void sumRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> basics.sum(null));
    }

    @Test
    void updateCopyReturnsModifiedCopyWithoutChangingOriginal() {
        int[] original = {3, 1, 4, 1, 5};
        int[] updated = basics.updateCopy(original, 2, 99);
        assertArrayEquals(new int[]{3, 1, 99, 1, 5}, updated);
        assertArrayEquals(new int[]{3, 1, 4, 1, 5}, original);
        assertNotSame(original, updated);
    }

    @Test
    void updateCopyWorksOnBoundaryIndicesAndDuplicates() {
        int[] original = {7, 7, 7};
        assertArrayEquals(new int[]{8, 7, 7}, basics.updateCopy(original, 0, 8));
        assertArrayEquals(new int[]{7, 7, 8}, basics.updateCopy(original, 2, 8));
        assertArrayEquals(new int[]{7, 7, 7}, original);
    }

    @Test
    void updateCopyRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> basics.updateCopy(null, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> basics.updateCopy(new int[]{1, 2}, -1, 5));
        assertThrows(IllegalArgumentException.class, () -> basics.updateCopy(new int[]{1, 2}, 2, 5));
        assertThrows(IllegalArgumentException.class, () -> basics.updateCopy(new int[0], 0, 5));
    }
}
