package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class QuickSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {-42};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {-42}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {1, 2, 3, 4, 5, 6, 7};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {7, 6, 5, 4, 3, 2, 1};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7}, values);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {5, 1, 5, 5, 2, 1, 5, 2};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 5, 5, 5, 5}, values);
    }

    @Test
    void sortsAllEqualValues() {
        int[] values = {4, 4, 4, 4, 4, 4};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {4, 4, 4, 4, 4, 4}, values);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {-3, 8, -15, 0, 0, -1};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {-15, -3, -1, 0, 0, 8}, values);
    }

    @Test
    void sortsExtremeIntegerValues() {
        int[] values = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        QuickSort.sort(values);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(505L);
        for (int trial = 0; trial < 100; trial++) {
            int[] input = randomArray(random, random.nextInt(80));
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            QuickSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> QuickSort.sort(null));
    }

    private static int[] randomArray(Random random, int size) {
        int[] values = new int[size];
        for (int index = 0; index < size; index++) {
            values[index] = random.nextInt(21) - 10;
        }
        return values;
    }
}
