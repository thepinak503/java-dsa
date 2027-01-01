package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BubbleSortTest {

    @Test
    void sortsEmptyArray() {
        int[] values = {};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {}, values);
        BubbleSort.sortOptimized(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        int[] values = {42};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {42}, values);
        BubbleSort.sortOptimized(values);
        assertArrayEquals(new int[] {42}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        int[] values = {-3, 0, 1, 2, 5, 9};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {-3, 0, 1, 2, 5, 9}, values);
        BubbleSort.sortOptimized(values);
        assertArrayEquals(new int[] {-3, 0, 1, 2, 5, 9}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        int[] values = {9, 7, 5, 3, 1, -2};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {-2, 1, 3, 5, 7, 9}, values);
        int[] again = {9, 7, 5, 3, 1, -2};
        BubbleSort.sortOptimized(again);
        assertArrayEquals(new int[] {-2, 1, 3, 5, 7, 9}, again);
    }

    @Test
    void sortsDuplicates() {
        int[] values = {4, 2, 4, 1, 2, 4, 1};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 4, 4, 4}, values);
        int[] again = {4, 2, 4, 1, 2, 4, 1};
        BubbleSort.sortOptimized(again);
        assertArrayEquals(new int[] {1, 1, 2, 2, 4, 4, 4}, again);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {-1, -100, -5, -3};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {-100, -5, -3, -1}, values);
        BubbleSort.sortOptimized(values);
        assertArrayEquals(new int[] {-100, -5, -3, -1}, values);
    }

    @Test
    void sortsExtremeIntegerValues() {
        int[] values = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        BubbleSort.sort(values);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, values);
        int[] again = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        BubbleSort.sortOptimized(again);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}, again);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(101L);
        for (int trial = 0; trial < 80; trial++) {
            int[] input = randomArray(random, random.nextInt(60), -50, 50);
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] basic = input.clone();
            BubbleSort.sort(basic);
            assertArrayEquals(expected, basic);
            int[] optimized = input.clone();
            BubbleSort.sortOptimized(optimized);
            assertArrayEquals(expected, optimized);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> BubbleSort.sort(null));
        assertThrows(IllegalArgumentException.class, () -> BubbleSort.sortOptimized(null));
    }

    private static int[] randomArray(Random random, int size, int minimum, int maximum) {
        int[] values = new int[size];
        int range = maximum - minimum + 1;
        for (int index = 0; index < size; index++) {
            values[index] = minimum + random.nextInt(range);
        }
        return values;
    }
}
