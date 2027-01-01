package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RadixSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {12};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {12}, values);
    }

    @Test
    void sortsZeroesOnly() {
        int[] values = {0, 0, 0};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {0, 0, 0}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {1, 12, 123, 1234};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {1, 12, 123, 1234}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {1234, 123, 12, 1};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {1, 12, 123, 1234}, values);
    }

    @Test
    void sortsDuplicatesAndDifferentDigitLengths() {
        int[] values = {170, 45, 75, 90, 802, 24, 2, 66};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {2, 24, 45, 66, 75, 90, 170, 802}, values);
    }

    @Test
    void sortsMaximumIntegerValue() {
        int[] values = {Integer.MAX_VALUE, 0, 5, Integer.MAX_VALUE, 999999999};
        RadixSort.sort(values);
        assertArrayEquals(new int[] {0, 5, 999999999, Integer.MAX_VALUE, Integer.MAX_VALUE}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomNonNegativeArrays() {
        Random random = new Random(808L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = new int[random.nextInt(60)];
            for (int index = 0; index < input.length; index++) {
                input[index] = random.nextInt(Integer.MAX_VALUE);
            }
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            RadixSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsNegativeValues() {
        assertThrows(IllegalArgumentException.class, () -> RadixSort.sort(new int[] {5, -5, 10}));
        assertThrows(IllegalArgumentException.class, () -> RadixSort.sort(new int[] {-1}));
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> RadixSort.sort(null));
    }
}
