package com.dsa.stage01.loops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NestedLoopUtilsTest {
    @Test
    void multiplicationGridBuildsRowsAndColumns() {
        assertEquals("1", NestedLoopUtils.multiplicationGrid(1));
        assertEquals("1 2 3\n2 4 6\n3 6 9", NestedLoopUtils.multiplicationGrid(3));
        assertEquals("1 2\n2 4", NestedLoopUtils.multiplicationGrid(2));
    }

    @Test
    void multiplicationGridRejectsNonPositiveSize() {
        assertThrows(IllegalArgumentException.class, () -> NestedLoopUtils.multiplicationGrid(0));
        assertThrows(IllegalArgumentException.class, () -> NestedLoopUtils.multiplicationGrid(-1));
    }

    @Test
    void countPairsFindsPairsWithGivenSum() {
        assertEquals(2, NestedLoopUtils.countPairs(new int[]{1, 5, 7, -1}, 6));
        assertEquals(3, NestedLoopUtils.countPairs(new int[]{1, 1, 1}, 2));
        assertEquals(0, NestedLoopUtils.countPairs(new int[]{1, 2, 3}, 10));
        assertEquals(1, NestedLoopUtils.countPairs(new int[]{-2, 2}, 0));
    }

    @Test
    void countPairsHandlesEmptyAndSingleElementArrays() {
        assertEquals(0, NestedLoopUtils.countPairs(new int[]{}, 5));
        assertEquals(0, NestedLoopUtils.countPairs(new int[]{5}, 10));
    }

    @Test
    void countPairsRejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> NestedLoopUtils.countPairs(null, 5));
    }
}
