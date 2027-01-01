package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ArraySearchTest {

    private final ArraySearch search = new ArraySearch();

    @Test
    void linearSearchFindsFirstOccurrence() {
        int[] arr = {4, 7, 4, 9, 4};
        assertEquals(0, search.linearSearch(arr, 4));
        assertEquals(1, search.linearSearch(arr, 7));
        assertEquals(3, search.linearSearch(arr, 9));
    }

    @Test
    void linearSearchHandlesEmptySingleNegativeAndMissingTargets() {
        assertEquals(-1, search.linearSearch(new int[0], 1));
        assertEquals(0, search.linearSearch(new int[]{-5}, -5));
        assertEquals(-1, search.linearSearch(new int[]{-5, 0, 5}, 3));
        assertEquals(1, search.linearSearch(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE));
    }

    @Test
    void lastIndexReturnsLastOccurrenceOrMinusOne() {
        int[] arr = {2, 8, 2, 5, 2};
        assertEquals(4, search.lastIndex(arr, 2));
        assertEquals(1, search.lastIndex(arr, 8));
        assertEquals(-1, search.lastIndex(arr, 99));
        assertEquals(-1, search.lastIndex(new int[0], 2));
    }

    @Test
    void containsReflectsPresenceOfTarget() {
        int[] arr = {3, 6, 9};
        assertTrue(search.contains(arr, 3));
        assertTrue(search.contains(arr, 9));
        assertFalse(search.contains(arr, 4));
        assertFalse(search.contains(new int[0], 0));
    }

    @Test
    void findAllReturnsEveryIndexInAscendingOrder() {
        assertEquals(List.of(0, 2, 4), search.findAll(new int[]{1, 2, 1, 3, 1}, 1));
        assertEquals(List.of(1), search.findAll(new int[]{5, 6, 7}, 6));
        assertTrue(search.findAll(new int[]{5, 6, 7}, 8).isEmpty());
        assertTrue(search.findAll(new int[0], 1).isEmpty());
    }

    @Test
    void searchMethodsRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> search.linearSearch(null, 1));
        assertThrows(IllegalArgumentException.class, () -> search.lastIndex(null, 1));
        assertThrows(IllegalArgumentException.class, () -> search.contains(null, 1));
        assertThrows(IllegalArgumentException.class, () -> search.findAll(null, 1));
    }
}
