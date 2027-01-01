package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayRotationTest {

    private final ArrayRotation rotation = new ArrayRotation();

    @Test
    void reverseInPlaceReversesFullAndPartialRanges() {
        int[] arr = {1, 2, 3, 4, 5};
        rotation.reverseInPlace(arr, 0, 4);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, arr);

        int[] partial = {1, 2, 3, 4, 5};
        rotation.reverseInPlace(partial, 1, 3);
        assertArrayEquals(new int[]{1, 4, 3, 2, 5}, partial);

        int[] single = {9};
        rotation.reverseInPlace(single, 0, 0);
        assertArrayEquals(new int[]{9}, single);

        int[] even = {1, 2, 3, 4};
        rotation.reverseInPlace(even, 0, 3);
        assertArrayEquals(new int[]{4, 3, 2, 1}, even);
    }

    @Test
    void reverseInPlaceRejectsInvalidRange() {
        assertThrows(IllegalArgumentException.class, () -> rotation.reverseInPlace(null, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> rotation.reverseInPlace(new int[]{1, 2}, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> rotation.reverseInPlace(new int[]{1, 2}, 0, 2));
    }

    @Test
    void rotateLeftBruteAndOptimalMatchOnFixedCases() {
        int[] arr = {1, 2, 3, 4, 5};
        assertArrayEquals(new int[]{3, 4, 5, 1, 2}, rotation.rotateLeftBrute(arr, 2));
        assertArrayEquals(new int[]{3, 4, 5, 1, 2}, rotation.rotateLeft(arr, 2));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, rotation.rotateLeft(arr, 0));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, rotation.rotateLeft(arr, 5));
        assertArrayEquals(new int[]{2, 3, 4, 5, 1}, rotation.rotateLeft(arr, 6));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void rotateHandlesEmptyAndSingleElementArrays() {
        assertArrayEquals(new int[0], rotation.rotateLeftBrute(new int[0], 3));
        assertArrayEquals(new int[0], rotation.rotateLeft(new int[0], 3));
        assertArrayEquals(new int[0], rotation.rotateRight(new int[0], 3));
        assertArrayEquals(new int[]{7}, rotation.rotateLeft(new int[]{7}, 4));
        assertArrayEquals(new int[]{7}, rotation.rotateRight(new int[]{7}, 4));
    }

    @Test
    void rotateRightMatchesExpectedFixedCases() {
        int[] arr = {1, 2, 3, 4, 5};
        assertArrayEquals(new int[]{4, 5, 1, 2, 3}, rotation.rotateRight(arr, 2));
        assertArrayEquals(new int[]{5, 1, 2, 3, 4}, rotation.rotateRight(arr, 1));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, rotation.rotateRight(arr, 5));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void rotateRejectsNullAndNegativePositions() {
        assertThrows(IllegalArgumentException.class, () -> rotation.rotateLeft(null, 1));
        assertThrows(IllegalArgumentException.class, () -> rotation.rotateLeftBrute(null, 1));
        assertThrows(IllegalArgumentException.class, () -> rotation.rotateRight(null, 1));
        assertThrows(IllegalArgumentException.class, () -> rotation.rotateLeft(new int[]{1, 2}, -1));
        assertThrows(IllegalArgumentException.class, () -> rotation.rotateLeftBrute(new int[]{1, 2}, -1));
        assertThrows(IllegalArgumentException.class, () -> rotation.rotateRight(new int[]{1, 2}, -1));
    }

    @Test
    void seededRandomComparisonBetweenBruteAndOptimalRotations() {
        Random random = new Random(42L);
        for (int trial = 0; trial < 100; trial++) {
            int n = random.nextInt(15);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = random.nextInt(41) - 20;
            }
            int k = random.nextInt(30);
            int[] brute = rotation.rotateLeftBrute(arr, k);
            int[] optimal = rotation.rotateLeft(arr, k);
            assertArrayEquals(brute, optimal);
            if (n > 0) {
                int normalized = k % n;
                int[] right = rotation.rotateRight(arr, k);
                int[] equivalentLeft = rotation.rotateLeft(arr, (n - normalized) % n);
                assertArrayEquals(equivalentLeft, right);
            }
        }
    }
}
