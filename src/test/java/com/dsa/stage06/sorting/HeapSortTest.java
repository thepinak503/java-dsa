package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HeapSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {11};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {11}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {-4, -1, 0, 2, 3, 9};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {-4, -1, 0, 2, 3, 9}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {9, 7, 5, 3, 1, -1};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {-1, 1, 3, 5, 7, 9}, values);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {4, 2, 4, 4, 1, 2, 1};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 4, 4, 4}, values);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {-7, -3, -9, 0, -1};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {-9, -7, -3, -1, 0}, values);
    }

    @Test
    void sortsExtremeIntegerValues() {
        int[] values = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        HeapSort.sort(values);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(606L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = randomArray(random, random.nextInt(70));
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            HeapSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> HeapSort.sort(null));
    }

    private static int[] randomArray(Random random, int size) {
        int[] values = new int[size];
        for (int index = 0; index < size; index++) {
            values[index] = random.nextInt(101) - 50;
        }
        return values;
    }
}
