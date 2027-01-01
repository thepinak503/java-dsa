package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SelectionSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {-7};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {-7}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {1, 2, 3, 4, 5};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {5, 4, 3, 2, 1};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, values);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {3, 1, 3, 2, 1, 3};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {1, 1, 2, 3, 3, 3}, values);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {-4, -9, 0, -1, 2};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {-9, -4, -1, 0, 2}, values);
    }

    @Test
    void sortsExtremeIntegerValues() {
        int[] values = {Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1};
        SelectionSort.sort(values);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(202L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = randomArray(random, random.nextInt(60));
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            SelectionSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> SelectionSort.sort(null));
    }

    private static int[] randomArray(Random random, int size) {
        int[] values = new int[size];
        for (int index = 0; index < size; index++) {
            values[index] = random.nextInt(201) - 100;
        }
        return values;
    }
}
