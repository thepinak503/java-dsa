package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RotatedArraySearchTest {

    @Test
    void searchFindsTargetsAcrossBothRotatedSegments() {
        int[] array = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(4, RotatedArraySearch.search(array, 0));
        assertEquals(5, RotatedArraySearch.search(array, 1));
        assertEquals(6, RotatedArraySearch.search(array, 2));
        assertEquals(0, RotatedArraySearch.search(array, 4));
        assertEquals(3, RotatedArraySearch.search(array, 7));
    }

    @Test
    void searchReturnsMinusOneForMissingTargets() {
        int[] array = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(-1, RotatedArraySearch.search(array, 3));
        assertEquals(-1, RotatedArraySearch.search(array, 8));
        assertEquals(-1, RotatedArraySearch.search(array, -1));
    }

    @Test
    void searchHandlesUnrotatedEmptySingleAndTwoElementArrays() {
        int[] sorted = {1, 2, 3, 4, 5};
        for (int i = 0; i < sorted.length; i++) {
            assertEquals(i, RotatedArraySearch.search(sorted, sorted[i]));
        }
        assertEquals(-1, RotatedArraySearch.search(sorted, 6));
        assertEquals(-1, RotatedArraySearch.search(new int[0], 1));
        assertEquals(0, RotatedArraySearch.search(new int[]{7}, 7));
        assertEquals(-1, RotatedArraySearch.search(new int[]{7}, 8));
        assertEquals(1, RotatedArraySearch.search(new int[]{2, 1}, 1));
        assertEquals(0, RotatedArraySearch.search(new int[]{2, 1}, 2));
        assertEquals(0, RotatedArraySearch.search(new int[]{1, 2}, 1));
        assertEquals(1, RotatedArraySearch.search(new int[]{1, 2}, 2));
    }

    @Test
    void findMinHandlesRotatedUnrotatedAndSingleArrays() {
        assertEquals(0, RotatedArraySearch.findMin(new int[]{4, 5, 6, 7, 0, 1, 2}));
        assertEquals(1, RotatedArraySearch.findMin(new int[]{1, 2, 3, 4, 5}));
        assertEquals(1, RotatedArraySearch.findMin(new int[]{3, 1, 2}));
        assertEquals(1, RotatedArraySearch.findMin(new int[]{2, 3, 1}));
        assertEquals(1, RotatedArraySearch.findMin(new int[]{2, 1}));
        assertEquals(1, RotatedArraySearch.findMin(new int[]{1, 2}));
        assertEquals(5, RotatedArraySearch.findMin(new int[]{5}));
        assertEquals(-9, RotatedArraySearch.findMin(new int[]{3, 4, -9, -4, 0}));
    }

    @Test
    void seededRotationsAgreeWithSortedOrder() {
        Random random = new Random(505L);
        for (int trial = 0; trial < 80; trial++) {
            int size = 1 + random.nextInt(25);
            boolean[] used = new boolean[1000];
            int[] sorted = new int[size];
            int count = 0;
            while (count < size) {
                int value = random.nextInt(1000);
                if (!used[value]) {
                    used[value] = true;
                    sorted[count] = value;
                    count++;
                }
            }
            Arrays.sort(sorted);
            int rotation = random.nextInt(size);
            int[] rotated = new int[size];
            for (int i = 0; i < size; i++) {
                rotated[(i + rotation) % size] = sorted[i];
            }
            assertEquals(sorted[0], RotatedArraySearch.findMin(rotated));
            for (int value : sorted) {
                int index = RotatedArraySearch.search(rotated, value);
                assertTrue(index >= 0 && rotated[index] == value);
            }
            assertEquals(-1, RotatedArraySearch.search(rotated, -1));
        }
    }

    @Test
    void invalidInputIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> RotatedArraySearch.search(null, 1));
        assertThrows(IllegalArgumentException.class, () -> RotatedArraySearch.findMin(null));
        assertThrows(IllegalArgumentException.class, () -> RotatedArraySearch.findMin(new int[0]));
    }
}
