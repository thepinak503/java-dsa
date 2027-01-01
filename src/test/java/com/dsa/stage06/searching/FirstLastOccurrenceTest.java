package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FirstLastOccurrenceTest {

    @Test
    void findsFirstAndLastOccurrenceInArrayWithDuplicates() {
        int[] array = {1, 2, 2, 2, 3, 5, 5};
        assertEquals(1, FirstLastOccurrence.firstOccurrence(array, 2));
        assertEquals(3, FirstLastOccurrence.lastOccurrence(array, 2));
        assertEquals(3, FirstLastOccurrence.countOccurrences(array, 2));
        assertEquals(5, FirstLastOccurrence.firstOccurrence(array, 5));
        assertEquals(6, FirstLastOccurrence.lastOccurrence(array, 5));
        assertEquals(2, FirstLastOccurrence.countOccurrences(array, 5));
    }

    @Test
    void uniqueValuesReturnSingleIndexAndCountOne() {
        int[] array = {-8, -1, 0, 4, 9};
        assertEquals(0, FirstLastOccurrence.firstOccurrence(array, -8));
        assertEquals(0, FirstLastOccurrence.lastOccurrence(array, -8));
        assertEquals(1, FirstLastOccurrence.countOccurrences(array, -8));
        assertEquals(4, FirstLastOccurrence.firstOccurrence(array, 9));
        assertEquals(4, FirstLastOccurrence.lastOccurrence(array, 9));
        assertEquals(1, FirstLastOccurrence.countOccurrences(array, 9));
    }

    @Test
    void missingTargetReportsNoOccurrences() {
        int[] array = {1, 3, 3, 7};
        assertEquals(-1, FirstLastOccurrence.firstOccurrence(array, 0));
        assertEquals(-1, FirstLastOccurrence.lastOccurrence(array, 0));
        assertEquals(0, FirstLastOccurrence.countOccurrences(array, 0));
        assertEquals(-1, FirstLastOccurrence.firstOccurrence(array, 4));
        assertEquals(-1, FirstLastOccurrence.lastOccurrence(array, 4));
        assertEquals(0, FirstLastOccurrence.countOccurrences(array, 4));
        assertEquals(-1, FirstLastOccurrence.firstOccurrence(array, 8));
        assertEquals(-1, FirstLastOccurrence.lastOccurrence(array, 8));
        assertEquals(0, FirstLastOccurrence.countOccurrences(array, 8));
    }

    @Test
    void handlesEmptySingleAndAllEqualArrays() {
        assertEquals(-1, FirstLastOccurrence.firstOccurrence(new int[0], 1));
        assertEquals(-1, FirstLastOccurrence.lastOccurrence(new int[0], 1));
        assertEquals(0, FirstLastOccurrence.countOccurrences(new int[0], 1));
        int[] single = {6};
        assertEquals(0, FirstLastOccurrence.firstOccurrence(single, 6));
        assertEquals(0, FirstLastOccurrence.lastOccurrence(single, 6));
        assertEquals(1, FirstLastOccurrence.countOccurrences(single, 6));
        int[] equal = {4, 4, 4, 4};
        assertEquals(0, FirstLastOccurrence.firstOccurrence(equal, 4));
        assertEquals(3, FirstLastOccurrence.lastOccurrence(equal, 4));
        assertEquals(4, FirstLastOccurrence.countOccurrences(equal, 4));
    }

    @Test
    void handlesNegativeAndBoundaryValues() {
        int[] array = {Integer.MIN_VALUE, Integer.MIN_VALUE, -3, 0, Integer.MAX_VALUE};
        assertEquals(0, FirstLastOccurrence.firstOccurrence(array, Integer.MIN_VALUE));
        assertEquals(1, FirstLastOccurrence.lastOccurrence(array, Integer.MIN_VALUE));
        assertEquals(2, FirstLastOccurrence.countOccurrences(array, Integer.MIN_VALUE));
        assertEquals(4, FirstLastOccurrence.firstOccurrence(array, Integer.MAX_VALUE));
        assertEquals(4, FirstLastOccurrence.lastOccurrence(array, Integer.MAX_VALUE));
        assertEquals(1, FirstLastOccurrence.countOccurrences(array, Integer.MAX_VALUE));
        assertEquals(1, FirstLastOccurrence.countOccurrences(array, -3));
    }

    @Test
    void resultsAgreeWithLinearScanOnSeededRandomInputs() {
        Random random = new Random(303L);
        for (int trial = 0; trial < 100; trial++) {
            int size = random.nextInt(25);
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(15) - 7;
            }
            Arrays.sort(array);
            int target = random.nextInt(19) - 9;
            int expectedFirst = -1;
            int expectedLast = -1;
            int expectedCount = 0;
            for (int i = 0; i < size; i++) {
                if (array[i] == target) {
                    if (expectedFirst == -1) {
                        expectedFirst = i;
                    }
                    expectedLast = i;
                    expectedCount++;
                }
            }
            assertEquals(expectedFirst, FirstLastOccurrence.firstOccurrence(array, target));
            assertEquals(expectedLast, FirstLastOccurrence.lastOccurrence(array, target));
            assertEquals(expectedCount, FirstLastOccurrence.countOccurrences(array, target));
        }
    }

    @Test
    void nullArrayIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> FirstLastOccurrence.firstOccurrence(null, 1));
        assertThrows(IllegalArgumentException.class, () -> FirstLastOccurrence.lastOccurrence(null, 1));
        assertThrows(IllegalArgumentException.class, () -> FirstLastOccurrence.countOccurrences(null, 1));
    }
}
