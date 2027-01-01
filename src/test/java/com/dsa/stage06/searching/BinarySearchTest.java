package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BinarySearchTest {

    @Test
    void iterativeFindsElementsInSortedArray() {
        int[] array = {-9, -4, 0, 3, 7, 12, 25};
        assertEquals(0, BinarySearch.iterative(array, -9));
        assertEquals(2, BinarySearch.iterative(array, 0));
        assertEquals(3, BinarySearch.iterative(array, 3));
        assertEquals(6, BinarySearch.iterative(array, 25));
    }

    @Test
    void recursiveFindsElementsInSortedArray() {
        int[] array = {-9, -4, 0, 3, 7, 12, 25};
        assertEquals(0, BinarySearch.recursive(array, -9));
        assertEquals(2, BinarySearch.recursive(array, 0));
        assertEquals(3, BinarySearch.recursive(array, 3));
        assertEquals(6, BinarySearch.recursive(array, 25));
    }

    @Test
    void bothVariantsReturnMinusOneForMissingTargets() {
        int[] array = {1, 3, 5, 7};
        assertEquals(-1, BinarySearch.iterative(array, 0));
        assertEquals(-1, BinarySearch.iterative(array, 4));
        assertEquals(-1, BinarySearch.iterative(array, 8));
        assertEquals(-1, BinarySearch.recursive(array, 0));
        assertEquals(-1, BinarySearch.recursive(array, 4));
        assertEquals(-1, BinarySearch.recursive(array, 8));
    }

    @Test
    void bothVariantsHandleEmptyAndSingleElementArrays() {
        assertEquals(-1, BinarySearch.iterative(new int[0], 5));
        assertEquals(-1, BinarySearch.recursive(new int[0], 5));
        int[] single = {42};
        assertEquals(0, BinarySearch.iterative(single, 42));
        assertEquals(0, BinarySearch.recursive(single, 42));
        assertEquals(-1, BinarySearch.iterative(single, 41));
        assertEquals(-1, BinarySearch.recursive(single, 41));
    }

    @Test
    void bothVariantsHandleDuplicatesAndBoundaryValues() {
        int[] array = {Integer.MIN_VALUE, -5, -5, 0, 0, 0, Integer.MAX_VALUE};
        int minIndex = BinarySearch.iterative(array, Integer.MIN_VALUE);
        int maxIndex = BinarySearch.iterative(array, Integer.MAX_VALUE);
        assertEquals(0, minIndex);
        assertEquals(6, maxIndex);
        int duplicateIterative = BinarySearch.iterative(array, 0);
        int duplicateRecursive = BinarySearch.recursive(array, 0);
        assertTrue(duplicateIterative >= 3 && duplicateIterative <= 5);
        assertTrue(duplicateRecursive >= 3 && duplicateRecursive <= 5);
        assertEquals(0, array[duplicateIterative]);
        assertEquals(0, array[duplicateRecursive]);
    }

    @Test
    void iterativeAndRecursiveAgreeOnSeededRandomInputs() {
        Random random = new Random(2027L);
        for (int trial = 0; trial < 100; trial++) {
            int size = random.nextInt(30);
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(101) - 50;
            }
            Arrays.sort(array);
            int target = trial % 2 == 0
                    ? random.nextInt(101) - 50
                    : (size == 0 ? 0 : array[random.nextInt(size)]);
            int iterativeIndex = BinarySearch.iterative(array, target);
            int recursiveIndex = BinarySearch.recursive(array, target);
            if (Arrays.binarySearch(array, target) >= 0) {
                assertTrue(iterativeIndex >= 0 && array[iterativeIndex] == target);
                assertTrue(recursiveIndex >= 0 && array[recursiveIndex] == target);
            } else {
                assertEquals(-1, iterativeIndex);
                assertEquals(-1, recursiveIndex);
            }
        }
    }

    @Test
    void nullArrayIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.iterative(null, 1));
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.recursive(null, 1));
    }
}
