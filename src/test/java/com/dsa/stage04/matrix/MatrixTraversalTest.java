package com.dsa.stage04.matrix;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatrixTraversalTest {

    private static final int[][] GRID = {
            {1, 2, 3},
            {4, 5, 6}
    };

    @Test
    void rowMajorVisitsRowsFromLeftToRight() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6), MatrixTraversal.rowMajor(GRID));
        assertEquals(List.of(-1, 0, 9), MatrixTraversal.rowMajor(new int[][]{{-1, 0, 9}}));
    }

    @Test
    void columnMajorVisitsColumnsFromTopToBottom() {
        assertEquals(List.of(1, 4, 2, 5, 3, 6), MatrixTraversal.columnMajor(GRID));
        assertEquals(List.of(7, 8), MatrixTraversal.columnMajor(new int[][]{{7}, {8}}));
    }

    @Test
    void traversalsHandleEmptyAndZeroColumnMatrices() {
        assertTrue(MatrixTraversal.rowMajor(new int[0][0]).isEmpty());
        assertTrue(MatrixTraversal.columnMajor(new int[0][0]).isEmpty());
        assertTrue(MatrixTraversal.rowMajor(new int[2][0]).isEmpty());
        assertTrue(MatrixTraversal.columnMajor(new int[2][0]).isEmpty());
        assertTrue(MatrixTraversal.mainDiagonal(new int[2][0]).isEmpty());
        assertTrue(MatrixTraversal.antiDiagonal(new int[2][0]).isEmpty());
        assertEquals(List.of(5), MatrixTraversal.rowMajor(new int[][]{{5}}));
    }

    @Test
    void mainDiagonalWorksForSquareAndRectangularMatrices() {
        int[][] square = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(List.of(1, 5, 9), MatrixTraversal.mainDiagonal(square));
        assertEquals(List.of(1, 5), MatrixTraversal.mainDiagonal(GRID));
        assertEquals(List.of(1, 5), MatrixTraversal.mainDiagonal(new int[][]{{1, 2}, {3, 5}, {6, 7}}));
    }

    @Test
    void antiDiagonalWorksForSquareAndRectangularMatrices() {
        int[][] square = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(List.of(3, 5, 7), MatrixTraversal.antiDiagonal(square));
        assertEquals(List.of(3, 5), MatrixTraversal.antiDiagonal(GRID));
        assertEquals(List.of(2, 3), MatrixTraversal.antiDiagonal(new int[][]{{1, 2}, {3, 5}, {6, 7}}));
    }

    @Test
    void traversalRejectsInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixTraversal.rowMajor(null));
        assertThrows(IllegalArgumentException.class, () -> MatrixTraversal.columnMajor(new int[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixTraversal.mainDiagonal(new int[][]{null}));
        assertThrows(IllegalArgumentException.class, () -> MatrixTraversal.antiDiagonal(null));
    }
}
