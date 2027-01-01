package com.dsa.stage04.matrix;

public class MatrixSearch {

    public static boolean searchStaircase(int[][] matrix, int target) {
        int columns = validate(matrix);
        int rows = matrix.length;
        if (rows == 0 || columns == 0) {
            return false;
        }
        int row = 0;
        int column = columns - 1;
        while (row < rows && column >= 0) {
            int current = matrix[row][column];
            if (current == target) {
                return true;
            }
            if (current > target) {
                column--;
            } else {
                row++;
            }
        }
        return false;
    }

    public static boolean searchBrute(int[][] matrix, int target) {
        int columns = validate(matrix);
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < columns; column++) {
                if (matrix[row][column] == target) {
                    return true;
                }
            }
        }
        return false;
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
