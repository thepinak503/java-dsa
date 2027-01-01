package com.dsa.stage05.analysis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OperationCounterTest {

    @Test
    void linearSearchFindsFirstElementInOneStep() {
        int[] values = {4, 9, 1, 7, 3};
        assertEquals(1, OperationCounter.countLinearSearchSteps(values, 4));
    }

    @Test
    void linearSearchReturnsPositionOfMatch() {
        int[] values = {4, 9, 1, 7, 3};
        assertEquals(3, OperationCounter.countLinearSearchSteps(values, 1));
        assertEquals(5, OperationCounter.countLinearSearchSteps(values, 3));
    }

    @Test
    void linearSearchReturnsLengthWhenAbsent() {
        int[] values = {4, 9, 1, 7, 3};
        assertEquals(5, OperationCounter.countLinearSearchSteps(values, 100));
        assertEquals(0, OperationCounter.countLinearSearchSteps(new int[0], 1));
    }

    @Test
    void linearSearchStepsNeverExceedLength() {
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8};
        for (int target = 0; target <= 9; target++) {
            int steps = OperationCounter.countLinearSearchSteps(values, target);
            assertTrue(steps <= values.length);
        }
    }

    @Test
    void binarySearchFindsMiddleElementInOneStep() {
        int[] sorted = {1, 3, 5, 7, 9};
        assertEquals(1, OperationCounter.countBinarySearchSteps(sorted, 5));
    }

    @Test
    void binarySearchWorstCaseStaysWithinLogBound() {
        int[] sizes = {1, 2, 3, 4, 7, 8, 15, 16, 31, 32, 100, 1000};
        for (int size : sizes) {
            int[] sorted = new int[size];
            for (int i = 0; i < size; i++) {
                sorted[i] = i * 2;
            }
            int floorLog = 31 - Integer.numberOfLeadingZeros(size);
            int maxAllowed = floorLog + 1;
            for (int target = -1; target <= size * 2; target++) {
                int steps = OperationCounter.countBinarySearchSteps(sorted, target);
                assertTrue(steps <= maxAllowed);
            }
        }
    }

    @Test
    void binarySearchIsFasterThanLinearSearchOnLargeSortedInput() {
        int[] sorted = new int[1024];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i * 3;
        }
        int target = sorted[sorted.length - 1];
        int linearSteps = OperationCounter.countLinearSearchSteps(sorted, target);
        int binarySteps = OperationCounter.countBinarySearchSteps(sorted, target);
        assertEquals(1024, linearSteps);
        assertTrue(binarySteps <= 11);
    }

    @Test
    void binarySearchRejectsUnsortedInput() {
        int[] unsorted = {3, 1, 2};
        assertThrows(IllegalArgumentException.class,
                () -> OperationCounter.countBinarySearchSteps(unsorted, 1));
    }

    @Test
    void nullInputsAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> OperationCounter.countLinearSearchSteps(null, 1));
        assertThrows(IllegalArgumentException.class,
                () -> OperationCounter.countBinarySearchSteps(null, 1));
    }

    @Test
    void loopStepsMatchIterationCount() {
        assertEquals(0, OperationCounter.countLoopSteps(0));
        assertEquals(1, OperationCounter.countLoopSteps(1));
        assertEquals(25, OperationCounter.countLoopSteps(25));
        assertThrows(IllegalArgumentException.class, () -> OperationCounter.countLoopSteps(-1));
    }

    @Test
    void binarySearchUsesExpectedStepsOnKnownQueries() {
        int[] sorted = {-5, -1, 0, 4, 8, 13, 21, 34};
        assertEquals(3, OperationCounter.countBinarySearchSteps(sorted, -5));
        assertEquals(1, OperationCounter.countBinarySearchSteps(sorted, 4));
        assertEquals(4, OperationCounter.countBinarySearchSteps(sorted, 34));
        assertEquals(4, OperationCounter.countBinarySearchSteps(sorted, 40));
        assertEquals(3, OperationCounter.countBinarySearchSteps(sorted, 3));
    }
}
