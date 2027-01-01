package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MergeSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {}, values);
        MergeSort.sortBottomUp(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {99};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {99}, values);
        MergeSort.sortBottomUp(values);
        assertArrayEquals(new int[] {99}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {1, 2, 3, 4, 5, 6};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, values);
        MergeSort.sortBottomUp(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {6, 5, 4, 3, 2, 1};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, values);
        int[] bottomUp = {6, 5, 4, 3, 2, 1};
        MergeSort.sortBottomUp(bottomUp);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, bottomUp);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {3, 1, 3, 2, 2, 1, 3};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 3, 3, 3}, values);
        int[] bottomUp = {3, 1, 3, 2, 2, 1, 3};
        MergeSort.sortBottomUp(bottomUp);
        assertArrayEquals(new int[] {1, 1, 2, 2, 3, 3, 3}, bottomUp);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {-5, 4, -12, 0, -1};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {-12, -5, -1, 0, 4}, values);
        MergeSort.sortBottomUp(values);
        assertArrayEquals(new int[] {-12, -5, -1, 0, 4}, values);
    }

    @Test
    void sortsExtremeIntegerValues() {
        int[] values = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        MergeSort.sort(values);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, values);
        int[] bottomUp = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        MergeSort.sortBottomUp(bottomUp);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, bottomUp);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(404L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = randomArray(random, random.nextInt(70));
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] recursive = input.clone();
            MergeSort.sort(recursive);
            assertArrayEquals(expected, recursive);
            int[] bottomUp = input.clone();
            MergeSort.sortBottomUp(bottomUp);
            assertArrayEquals(expected, bottomUp);
        }
    }

    @Test
    void sortsOddLengthAndPowerOfTwoArrays() {
        int[] odd = {9, 3, 7, 1, 5};
        MergeSort.sortBottomUp(odd);
        assertArrayEquals(new int[] {1, 3, 5, 7, 9}, odd);
        int[] powerOfTwo = {8, 4, 6, 2, 7, 3, 5, 1};
        MergeSort.sortBottomUp(powerOfTwo);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7, 8}, powerOfTwo);
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> MergeSort.sort(null));
        assertThrows(IllegalArgumentException.class, () -> MergeSort.sortBottomUp(null));
    }

    private static int[] randomArray(Random random, int size) {
        int[] values = new int[size];
        for (int index = 0; index < size; index++) {
            values[index] = random.nextInt(1001) - 500;
        }
        return values;
    }
}
