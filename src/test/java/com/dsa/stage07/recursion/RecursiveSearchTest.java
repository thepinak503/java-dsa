package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RecursiveSearchTest {
    @Test
    void binarySearchRecursiveFindsElements() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(0, RecursiveSearch.binarySearchRecursive(arr, 1));
        assertEquals(2, RecursiveSearch.binarySearchRecursive(arr, 5));
        assertEquals(4, RecursiveSearch.binarySearchRecursive(arr, 9));
        assertEquals(-1, RecursiveSearch.binarySearchRecursive(arr, 4));
        assertEquals(-1, RecursiveSearch.binarySearchRecursive(arr, 10));
    }
    @Test
    void linearSearchRecursiveFindsElements() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(0, RecursiveSearch.linearSearchRecursive(arr, 1));
        assertEquals(2, RecursiveSearch.linearSearchRecursive(arr, 5));
        assertEquals(-1, RecursiveSearch.linearSearchRecursive(arr, 4));
    }
    @Test
    void emptyArrayReturnsNotFound() {
        assertEquals(-1, RecursiveSearch.binarySearchRecursive(new int[]{}, 1));
        assertEquals(-1, RecursiveSearch.linearSearchRecursive(new int[]{}, 1));
    }
}