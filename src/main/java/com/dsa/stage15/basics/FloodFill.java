package com.dsa.stage15.basics;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class FloodFill {

    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int[][] floodFill(int[][] image, int startRow, int startColumn, int newColor) {
        validateImage(image);
        if (startRow < 0 || startRow >= image.length || startColumn < 0 || startColumn >= image[0].length) {
            throw new IllegalArgumentException("Start pixel is outside the image");
        }
        int[][] result = copyImage(image);
        int originalColor = result[startRow][startColumn];
        if (originalColor == newColor) {
            return result;
        }
        int rows = result.length;
        int columns = result[0].length;
        Deque<int[]> queue = new ArrayDeque<>();
        result[startRow][startColumn] = newColor;
        queue.addLast(new int[]{startRow, startColumn});
        while (!queue.isEmpty()) {
            int[] cell = queue.removeFirst();
            for (int[] direction : DIRECTIONS) {
                int nextRow = cell[0] + direction[0];
                int nextColumn = cell[1] + direction[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                if (result[nextRow][nextColumn] != originalColor) {
                    continue;
                }
                result[nextRow][nextColumn] = newColor;
                queue.addLast(new int[]{nextRow, nextColumn});
            }
        }
        return result;
    }

    private void validateImage(int[][] image) {
        if (image == null) {
            throw new IllegalArgumentException("Image must not be null");
        }
        if (image.length == 0) {
            throw new IllegalArgumentException("Image must have at least one row");
        }
        if (image[0] == null) {
            throw new IllegalArgumentException("Image row must not be null");
        }
        int columns = image[0].length;
        if (columns == 0) {
            throw new IllegalArgumentException("Image must have at least one column");
        }
        for (int[] row : image) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("Image must be rectangular");
            }
        }
    }

    private int[][] copyImage(int[][] image) {
        int[][] copy = new int[image.length][];
        for (int row = 0; row < image.length; row++) {
            copy[row] = Arrays.copyOf(image[row], image[row].length);
        }
        return copy;
    }
}
