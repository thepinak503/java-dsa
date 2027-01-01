package com.dsa.stage13.tries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TrieWordSearch {
    private final TrieNode root = new TrieNode();
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public void insert(String word) {
        if (word == null) return;
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
        node.isEndOfWord = true;
    }

    public List<String> findWords(char[][] board, String[] words) {
        if (board == null || board.length == 0 || words == null) return List.of();
        for (String word : words) {
            if (word != null && !word.isEmpty()) {
                insert(word);
            }
        }
        Set<String> found = new HashSet<>();
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                dfs(board, r, c, root, visited, found, new StringBuilder());
            }
        }
        return new ArrayList<>(found);
    }

    private void dfs(char[][] board, int r, int c, TrieNode node, boolean[][] visited, Set<String> found, StringBuilder path) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || visited[r][c]) return;
        char ch = board[r][c];
        int idx = ch - 'a';
        if (node.children[idx] == null) return;
        TrieNode next = node.children[idx];
        visited[r][c] = true;
        path.append(ch);
        if (next.isEndOfWord) {
            found.add(path.toString());
        }
        for (int[] dir : DIRECTIONS) {
            dfs(board, r + dir[0], c + dir[1], next, visited, found, path);
        }
        path.deleteCharAt(path.length() - 1);
        visited[r][c] = false;
    }
}