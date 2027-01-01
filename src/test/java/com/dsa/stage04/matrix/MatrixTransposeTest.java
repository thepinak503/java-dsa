package com.dsa.stage04.matrix;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatrixTransposeTest {

    @Test
    void transposeSquareInPlaceSwapsAcrossDiagonal() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        MatrixTranspose.transposeSquareInPlace(matrix);
        int[][] expected = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        assertTrue(Arrays.deepEquals(expected, matrix));
    }

    @Test
    void transposeSquareInPlaceHandlesOneAndEmptyMatrices() {
        int[][] single = {{4}};
        MatrixTranspose.transposeSquareInPlace(single);
        assertArrayEquals(new int[]{4}, single[0]);
        int[][] empty = new int[0][0];
        MatrixTranspose.transposeSquareInPlace(empty);
        assertEquals(0, empty.length);
    }

    @Test
    void transposeSquareInPlaceRejectsNonSquareAndInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transposeSquareInPlace(new int[][]{{1, 2, 3}, {4, 5, 6}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transposeSquareInPlace(null));
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transposeSquareInPlace(new int[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transposeSquareInPlace(new int[][]{null}));
    }

    @Test
    void transposeReturnsNewRectangularMatrix() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        int[][] transposed = MatrixTranspose.transpose(matrix);
        int[][] expected = {{1, 4}, {2, 5}, {3, 6}};
        assertTrue(Arrays.deepEquals(expected, transposed));
        int[][] original = {{1, 2, 3}, {4, 5, 6}};
        assertTrue(Arrays.deepEquals(original, matrix));
    }

    @Test
    void transposeHandlesTallMatrixAndBoundaries() {
        int[][] tall = {{1, 2}, {3, 4}, {5, 6}};
        int[][] transposed = MatrixTranspose.transpose(tall);
        int[][] expected = {{1, 3, 5}, {2, 4, 6}};
        assertTrue(Arrays.deepEquals(expected, transposed));
        assertTrue(Arrays.deepEquals(new int[][]{{7}}, MatrixTranspose.transpose(new int[][]{{7}})));
        assertEquals(0, MatrixTranspose.transpose(new int[0][0]).length);
        int[][] zeroColumns = MatrixTranspose.transpose(new int[2][0]);
        assertEquals(0, zeroColumns.length);
    }

    @Test
    void transposeRejectsInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transpose(null));
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transpose(new int[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixTranspose.transpose(new int[][]{null}));
    }
}
