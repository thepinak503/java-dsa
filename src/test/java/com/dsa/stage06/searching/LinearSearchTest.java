package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LinearSearchTest {

    @Test
    void findFirstReturnsFirstMatchingIndex() {
        int[] array = {7, 3, 9, 3, 5};
        assertEquals(1, LinearSearch.findFirst(array, 3));
        assertEquals(0, LinearSearch.findFirst(array, 7));
        assertEquals(4, LinearSearch.findFirst(array, 5));
    }

    @Test
    void findFirstReturnsMinusOneWhenTargetIsAbsent() {
        int[] array = {2, 4, 6, 8};
        assertEquals(-1, LinearSearch.findFirst(array, 1));
        assertEquals(-1, LinearSearch.findFirst(array, 5));
        assertEquals(-1, LinearSearch.findFirst(array, 9));
    }

    @Test
    void findFirstHandlesEmptyAndSingleElementArrays() {
        assertEquals(-1, LinearSearch.findFirst(new int[0], 10));
        assertEquals(0, LinearSearch.findFirst(new int[]{-4}, -4));
        assertEquals(-1, LinearSearch.findFirst(new int[]{-4}, 4));
    }

    @Test
    void findFirstHandlesNegativeAndBoundaryValues() {
        int[] array = {Integer.MIN_VALUE, -10, -10, 0, Integer.MAX_VALUE};
        assertEquals(0, LinearSearch.findFirst(array, Integer.MIN_VALUE));
        assertEquals(1, LinearSearch.findFirst(array, -10));
        assertEquals(3, LinearSearch.findFirst(array, 0));
        assertEquals(4, LinearSearch.findFirst(array, Integer.MAX_VALUE));
    }

    @Test
    void findAllReturnsEveryMatchingIndexInOrder() {
        int[] array = {4, 9, 4, 1, 4};
        assertArrayEquals(new int[]{0, 2, 4}, LinearSearch.findAll(array, 4));
        assertArrayEquals(new int[]{3}, LinearSearch.findAll(array, 1));
    }

    @Test
    void findAllReturnsEmptyArrayWhenThereAreNoMatches() {
        assertArrayEquals(new int[0], LinearSearch.findAll(new int[]{1, 2, 3}, 8));
        assertArrayEquals(new int[0], LinearSearch.findAll(new int[0], 8));
    }

    @Test
    void findAllHandlesDuplicatesNegativeValuesAndBoundaries() {
        int[] array = {-7, 0, -7, Integer.MIN_VALUE, Integer.MAX_VALUE, -7};
        assertArrayEquals(new int[]{0, 2, 5}, LinearSearch.findAll(array, -7));
        assertArrayEquals(new int[]{3}, LinearSearch.findAll(array, Integer.MIN_VALUE));
        assertArrayEquals(new int[]{4}, LinearSearch.findAll(array, Integer.MAX_VALUE));
        assertArrayEquals(new int[]{1}, LinearSearch.findAll(array, 0));
    }

    @Test
    void nullArrayIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> LinearSearch.findFirst(null, 1));
        assertThrows(IllegalArgumentException.class, () -> LinearSearch.findAll(null, 1));
    }
}
