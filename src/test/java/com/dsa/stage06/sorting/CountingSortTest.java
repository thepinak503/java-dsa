package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CountingSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {7};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {7}, values);
    }

    @Test
    void sortsZeroesOnly() {
        int[] values = {0, 0, 0, 0};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {0, 0, 0, 0}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {0, 1, 2, 3, 4, 5};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4, 5}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {8, 5, 3, 2, 1, 0};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {0, 1, 2, 3, 5, 8}, values);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {4, 2, 2, 8, 3, 3, 1};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {1, 2, 2, 3, 3, 4, 8}, values);
    }

    @Test
    void sortsSparseValuesWithLargeGaps() {
        int[] values = {100, 0, 55, 100, 1};
        CountingSort.sort(values);
        assertArrayEquals(new int[] {0, 1, 55, 100, 100}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomNonNegativeArrays() {
        Random random = new Random(707L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = new int[random.nextInt(60)];
            for (int index = 0; index < input.length; index++) {
                input[index] = random.nextInt(40);
            }
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            CountingSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsNegativeValues() {
        assertThrows(IllegalArgumentException.class, () -> CountingSort.sort(new int[] {2, -1, 3}));
        assertThrows(IllegalArgumentException.class, () -> CountingSort.sort(new int[] {-5}));
    }

    @Test
    void rejectsValueTooLargeToCount() {
        assertThrows(IllegalArgumentException.class, () -> CountingSort.sort(new int[] {1, Integer.MAX_VALUE}));
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> CountingSort.sort(null));
    }
}
