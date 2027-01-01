package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayRecursionTest {
    @Test
    void sumHandlesEmptyAndSingleElement() {
        assertEquals(0, ArrayRecursion.sum(new int[]{}));
        assertEquals(5, ArrayRecursion.sum(new int[]{5}));
    }
    @Test
    void sumHandlesMultipleElements() {
        assertEquals(15, ArrayRecursion.sum(new int[]{1, 2, 3, 4, 5}));
        assertEquals(-3, ArrayRecursion.sum(new int[]{-1, -2}));
    }
    @Test
    void maxHandlesSingleAndMultiple() {
        assertEquals(5, ArrayRecursion.max(new int[]{5}));
        assertEquals(7, ArrayRecursion.max(new int[]{1, 7, 3, 5}));
        assertEquals(-1, ArrayRecursion.max(new int[]{-5, -1, -3}));
    }
    @Test
    void isSortedDetectsSortedAndUnsorted() {
        assertTrue(ArrayRecursion.isSorted(new int[]{}));
        assertTrue(ArrayRecursion.isSorted(new int[]{1}));
        assertTrue(ArrayRecursion.isSorted(new int[]{1, 2, 3, 4}));
        assertFalse(ArrayRecursion.isSorted(new int[]{1, 3, 2, 4}));
    }
    @Test
    void reverseInPlaceMutatesArray() {
        int[] arr = {1, 2, 3, 4, 5};
        ArrayRecursion.reverseInPlace(arr);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, arr);
    }
    @Test
    void containsFindsAndMisses() {
        assertTrue(ArrayRecursion.contains(new int[]{1, 2, 3}, 2));
        assertFalse(ArrayRecursion.contains(new int[]{1, 2, 3}, 4));
        assertFalse(ArrayRecursion.contains(new int[]{}, 1));
    }
}