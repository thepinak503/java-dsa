package com.dsa.stage15.basics;

import java.util.ArrayDeque;
import java.util.Deque;

public class IslandProblems {

    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int countIslands(int[][] grid) {
        validateGrid(grid);
        if (grid.length == 0) {
            return 0;
        }
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int islands = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (grid[row][column] == 1 && !visited[row][column]) {
                    islands++;
                    explore(grid, visited, row, column);
                }
            }
        }
        return islands;
    }

    public int maxAreaOfIsland(int[][] grid) {
        validateGrid(grid);
        if (grid.length == 0) {
            return 0;
        }
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int maxArea = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (grid[row][column] == 1 && !visited[row][column]) {
                    maxArea = Math.max(maxArea, explore(grid, visited, row, column));
                }
            }
        }
        return maxArea;
    }

    public int numEnclaves(int[][] grid) {
        validateGrid(grid);
        if (grid.length == 0) {
            return 0;
        }
        int rows = grid.length;
        int columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        Deque<int[]> queue = new ArrayDeque<>();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                boolean onBoundary = row == 0 || row == rows - 1 || column == 0 || column == columns - 1;
                if (onBoundary && grid[row][column] == 1 && !visited[row][column]) {
                    visited[row][column] = true;
                    queue.addLast(new int[]{row, column});
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.removeFirst();
            for (int[] direction : DIRECTIONS) {
                int nextRow = cell[0] + direction[0];
                int nextColumn = cell[1] + direction[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                if (grid[nextRow][nextColumn] == 1 && !visited[nextRow][nextColumn]) {
                    visited[nextRow][nextColumn] = true;
                    queue.addLast(new int[]{nextRow, nextColumn});
                }
            }
        }
        int enclaves = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 1 && !visited[row][column]) {
                    enclaves++;
                }
            }
        }
        return enclaves;
    }

    private int explore(int[][] grid, boolean[][] visited, int startRow, int startColumn) {
        int rows = grid.length;
        int columns = grid[0].length;
        int area = 0;
        Deque<int[]> stack = new ArrayDeque<>();
        visited[startRow][startColumn] = true;
        stack.push(new int[]{startRow, startColumn});
        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            area++;
            for (int[] direction : DIRECTIONS) {
                int nextRow = cell[0] + direction[0];
                int nextColumn = cell[1] + direction[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                if (grid[nextRow][nextColumn] == 1 && !visited[nextRow][nextColumn]) {
                    visited[nextRow][nextColumn] = true;
                    stack.push(new int[]{nextRow, nextColumn});
                }
            }
        }
        return area;
    }

    private void validateGrid(int[][] grid) {
        if (grid == null) {
            throw new IllegalArgumentException("Grid must not be null");
        }
        if (grid.length == 0) {
            return;
        }
        if (grid[0] == null) {
            throw new IllegalArgumentException("Grid row must not be null");
        }
        int columns = grid[0].length;
        for (int[] row : grid) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("Grid must be rectangular");
            }
            for (int value : row) {
                if (value != 0 && value != 1) {
                    throw new IllegalArgumentException("Grid values must be 0 or 1: " + value);
                }
            }
        }
    }
}
