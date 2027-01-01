package com.dsa.stage04.matrix;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatrixRotationTest {

    @Test
    void rotate90ClockwiseRotatesSquareInPlace() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        MatrixRotation.rotate90Clockwise(matrix);
        int[][] expected = {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}};
        assertTrue(Arrays.deepEquals(expected, matrix));
    }

    @Test
    void rotate90ClockwiseHandlesSmallAndEmptySquares() {
        int[][] two = {{1, 2}, {3, 4}};
        MatrixRotation.rotate90Clockwise(two);
        assertTrue(Arrays.deepEquals(new int[][]{{3, 1}, {4, 2}}, two));
        int[][] single = {{5}};
        MatrixRotation.rotate90Clockwise(single);
        assertArrayEquals(new int[]{5}, single[0]);
        int[][] empty = new int[0][0];
        MatrixRotation.rotate90Clockwise(empty);
        assertEquals(0, empty.length);
    }

    @Test
    void rotate90ClockwiseRejectsNonSquareAndInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixRotation.rotate90Clockwise(new int[][]{{1, 2, 3}, {4, 5, 6}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixRotation.rotate90Clockwise(null));
        assertThrows(IllegalArgumentException.class, () -> MatrixRotation.rotate90Clockwise(new int[][]{{1, 2}, {3}}));
    }

    @Test
    void rotate90ClockwiseBruteRotatesRectangularMatrix() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        int[][] rotated = MatrixRotation.rotate90ClockwiseBrute(matrix);
        int[][] expected = {{4, 1}, {5, 2}, {6, 3}};
        assertTrue(Arrays.deepEquals(expected, rotated));
        assertTrue(Arrays.deepEquals(new int[][]{{1, 2, 3}, {4, 5, 6}}, matrix));
    }

    @Test
    void rotate90ClockwiseBruteHandlesEmptyAndSingle() {
        assertTrue(Arrays.deepEquals(new int[][]{{9}}, MatrixRotation.rotate90ClockwiseBrute(new int[][]{{9}})));
        assertEquals(0, MatrixRotation.rotate90ClockwiseBrute(new int[0][0]).length);
        int[][] tall = MatrixRotation.rotate90ClockwiseBrute(new int[][]{{1, 2}, {3, 4}, {5, 6}});
        assertTrue(Arrays.deepEquals(new int[][]{{5, 3, 1}, {6, 4, 2}}, tall));
    }

    @Test
    void rotate90ClockwiseBruteRejectsInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixRotation.rotate90ClockwiseBrute(null));
        assertThrows(IllegalArgumentException.class, () -> MatrixRotation.rotate90ClockwiseBrute(new int[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixRotation.rotate90ClockwiseBrute(new int[][]{null}));
    }

    @Test
    void inPlaceRotationMatchesBruteForceOnSeededSquares() {
        Random random = new Random(4021L);
        for (int size = 0; size <= 6; size++) {
            for (int trial = 0; trial < 20; trial++) {
                int[][] original = new int[size][size];
                for (int row = 0; row < size; row++) {
                    for (int column = 0; column < size; column++) {
                        original[row][column] = random.nextInt(41) - 20;
                    }
                }
                int[][] inPlace = copy(original);
                MatrixRotation.rotate90Clockwise(inPlace);
                int[][] brute = MatrixRotation.rotate90ClockwiseBrute(original);
                assertTrue(Arrays.deepEquals(brute, inPlace));
            }
        }
    }

    private static int[][] copy(int[][] matrix) {
        int[][] result = new int[matrix.length][];
        for (int row = 0; row < matrix.length; row++) {
            result[row] = Arrays.copyOf(matrix[row], matrix[row].length);
        }
        return result;
    }
}
