package com.dsa.stage04.matrix;

public class MatrixRotation {

    public static void rotate90Clockwise(int[][] matrix) {
        int columns = validate(matrix);
        if (matrix.length != columns) {
            throw new IllegalArgumentException("In-place rotation requires a square matrix");
        }
        int size = matrix.length;
        for (int row = 0; row < size; row++) {
            for (int column = row + 1; column < size; column++) {
                int temporary = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = temporary;
            }
        }
        for (int row = 0; row < size; row++) {
            int left = 0;
            int right = size - 1;
            while (left < right) {
                int temporary = matrix[row][left];
                matrix[row][left] = matrix[row][right];
                matrix[row][right] = temporary;
                left++;
                right--;
            }
        }
    }

    public static int[][] rotate90ClockwiseBrute(int[][] matrix) {
        int columns = validate(matrix);
        int rows = matrix.length;
        int[][] rotated = new int[columns][rows];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                rotated[column][rows - 1 - row] = matrix[row][column];
            }
        }
        return rotated;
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
