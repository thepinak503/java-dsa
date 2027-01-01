package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class InsertionSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {17};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {17}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {-10, -2, 0, 3, 8};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {-10, -2, 0, 3, 8}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {8, 5, 2, 0, -2, -10};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {-10, -2, 0, 2, 5, 8}, values);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {2, 2, 1, 3, 1, 2};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 2, 3}, values);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {-1, -100, -5, -3};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {-100, -5, -3, -1}, values);
    }

    @Test
    void sortsExtremeIntegerValues() {
        int[] values = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        InsertionSort.sort(values);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(303L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = randomArray(random, random.nextInt(60));
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            InsertionSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> InsertionSort.sort(null));
    }

    private static int[] randomArray(Random random, int size) {
        int[] values = new int[size];
        for (int index = 0; index < size; index++) {
            values[index] = random.nextInt(41) - 20;
        }
        return values;
    }
}
