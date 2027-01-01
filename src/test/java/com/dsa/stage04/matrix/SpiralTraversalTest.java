package com.dsa.stage04.matrix;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SpiralTraversalTest {

    @Test
    void spiralOrderVisitsSquareMatrixClockwise() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(List.of(1, 2, 3, 6, 9, 8, 7, 4, 5), SpiralTraversal.spiralOrder(matrix));
    }

    @Test
    void spiralOrderVisitsWideAndTallMatrices() {
        int[][] wide = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        assertEquals(List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7), SpiralTraversal.spiralOrder(wide));
        int[][] tall = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {10, 11, 12}};
        assertEquals(List.of(1, 2, 3, 6, 9, 12, 11, 10, 7, 4, 5, 8), SpiralTraversal.spiralOrder(tall));
    }

    @Test
    void spiralOrderHandlesSingleRowAndSingleColumn() {
        assertEquals(List.of(1, 2, 3, 4), SpiralTraversal.spiralOrder(new int[][]{{1, 2, 3, 4}}));
        assertEquals(List.of(1, 2, 3, 4), SpiralTraversal.spiralOrder(new int[][]{{1}, {2}, {3}, {4}}));
        assertEquals(List.of(-5), SpiralTraversal.spiralOrder(new int[][]{{-5}}));
    }

    @Test
    void spiralOrderHandlesTwoByTwoAndEmptyMatrices() {
        assertEquals(List.of(1, 2, 4, 3), SpiralTraversal.spiralOrder(new int[][]{{1, 2}, {3, 4}}));
        assertTrue(SpiralTraversal.spiralOrder(new int[0][0]).isEmpty());
        assertTrue(SpiralTraversal.spiralOrder(new int[3][0]).isEmpty());
    }

    @Test
    void spiralOrderRejectsInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> SpiralTraversal.spiralOrder(null));
        assertThrows(IllegalArgumentException.class, () -> SpiralTraversal.spiralOrder(new int[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> SpiralTraversal.spiralOrder(new int[][]{null}));
    }
}
