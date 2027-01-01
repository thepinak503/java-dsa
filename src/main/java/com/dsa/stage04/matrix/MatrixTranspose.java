package com.dsa.stage04.matrix;

public class MatrixTranspose {

    public static void transposeSquareInPlace(int[][] matrix) {
        int columns = validate(matrix);
        if (matrix.length != columns) {
            throw new IllegalArgumentException("In-place transpose requires a square matrix");
        }
        for (int row = 0; row < matrix.length; row++) {
            for (int column = row + 1; column < columns; column++) {
                int temporary = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = temporary;
            }
        }
    }

    public static int[][] transpose(int[][] matrix) {
        int columns = validate(matrix);
        int rows = matrix.length;
        int[][] transposed = new int[columns][rows];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                transposed[column][row] = matrix[row][column];
            }
        }
        return transposed;
    }

    private static int validate(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix must not be null");
        }
        if (matrix.length == 0) {
            return 0;
        }
        if (matrix[0] == null) {
            throw new IllegalArgumentException("Matrix rows must not be null");
        }
        int columns = matrix[0].length;
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row] == null || matrix[row].length != columns) {
                throw new IllegalArgumentException("Matrix must be rectangular and contain no null rows");
            }
        }
        return columns;
    }
}
