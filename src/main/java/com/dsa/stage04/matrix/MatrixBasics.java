package com.dsa.stage04.matrix;

public class MatrixBasics {

    public static int[][] create(int rows, int columns) {
        return create(rows, columns, 0);
    }

    public static int[][] create(int rows, int columns, int initialValue) {
        if (rows < 0 || columns < 0) {
            throw new IllegalArgumentException("Rows and columns must be non-negative");
        }
        int[][] matrix = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                matrix[row][column] = initialValue;
            }
        }
        return matrix;
    }

    public static int rowSum(int[][] matrix, int row) {
        int columns = validate(matrix);
        if (row < 0 || row >= matrix.length) {
            throw new IllegalArgumentException("Row index out of bounds: " + row);
        }
        int sum = 0;
        for (int column = 0; column < columns; column++) {
            sum += matrix[row][column];
        }
        return sum;
    }

    public static int columnSum(int[][] matrix, int column) {
        int columns = validate(matrix);
        if (matrix.length == 0 || column < 0 || column >= columns) {
            throw new IllegalArgumentException("Column index out of bounds: " + column);
        }
        int sum = 0;
        for (int row = 0; row < matrix.length; row++) {
            sum += matrix[row][column];
        }
        return sum;
    }

    public static String toString(int[][] matrix) {
        int columns = validate(matrix);
        if (matrix.length == 0) {
            return "[]";
        }
        StringBuilder builder = new StringBuilder();
        for (int row = 0; row < matrix.length; row++) {
            if (row > 0) {
                builder.append('\n');
            }
            for (int column = 0; column < columns; column++) {
                if (column > 0) {
                    builder.append(' ');
                }
                builder.append(matrix[row][column]);
            }
        }
        return builder.toString();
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
