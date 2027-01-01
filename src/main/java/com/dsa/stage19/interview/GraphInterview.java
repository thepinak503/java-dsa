package com.dsa.stage19.interview;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GraphInterview {
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length, count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    bfs(grid, i, j);
                }
            }
        }
        return count;
    }
    private static void bfs(char[][] grid, int i, int j) {
        int m = grid.length, n = grid[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{i, j});
        grid[i][j] = '0';
        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            for (int[] d : dirs) {
                int ni = curr[0] + d[0], nj = curr[1] + d[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] == '1') {
                    grid[ni][nj] = '0';
                    q.add(new int[]{ni, nj});
                }
            }
        }
    }
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            adj.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) if (indegree[i] == 0) q.add(i);
        int count = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            count++;
            for (int v : adj.get(u)) {
                if (--indegree[v] == 0) q.add(v);
            }
        }
        return count == numCourses;
    }
    public static int shortestPathBfs(int[][] grid, int sr, int sc, int tr, int tc) {
        int m = grid.length, n = grid[0].length;
        if (grid[sr][sc] == 1 || grid[tr][tc] == 1) return -1;
        boolean[][] vis = new boolean[m][n];
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{sr, sc, 0});
        vis[sr][sc] = true;
        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            if (curr[0] == tr && curr[1] == tc) return curr[2];
            for (int[] d : dirs) {
                int ni = curr[0] + d[0], nj = curr[1] + d[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && !vis[ni][nj] && grid[ni][nj] == 0) {
                    vis[ni][nj] = true;
                    q.add(new int[]{ni, nj, curr[2] + 1});
                }
            }
        }
        return -1;
    }
    public static Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> clones = new HashMap<>();
        Deque<Node> q = new ArrayDeque<>();
        q.add(node);
        clones.put(node, new Node(node.val));
        while (!q.isEmpty()) {
            Node curr = q.poll();
            for (Node nei : curr.neighbors) {
                if (!clones.containsKey(nei)) {
                    clones.put(nei, new Node(nei.val));
                    q.add(nei);
                }
                clones.get(curr).neighbors.add(clones.get(nei));
            }
        }
        return clones.get(node);
    }
    public static class Node {
        public int val;
        public List<Node> neighbors;
        public Node(int val) { this.val = val; neighbors = new ArrayList<>(); }
    }
}