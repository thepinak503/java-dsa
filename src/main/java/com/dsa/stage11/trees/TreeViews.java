package com.dsa.stage11.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.TreeMap;

public class TreeViews {

    public static List<Integer> boundaryTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        result.add(root.val);
        if (isLeaf(root)) {
            return result;
        }
        addLeftBoundary(root.left, result);
        addLeaves(root, result);
        List<Integer> rightBoundary = new ArrayList<>();
        addRightBoundary(root.right, rightBoundary);
        for (int i = rightBoundary.size() - 1; i >= 0; i--) {
            result.add(rightBoundary.get(i));
        }
        return result;
    }

    public static List<List<Integer>> verticalOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        TreeMap<Integer, List<Integer>> columns = new TreeMap<>();
        Deque<NodeColumn> queue = new ArrayDeque<>();
        queue.add(new NodeColumn(root, 0));
        while (!queue.isEmpty()) {
            NodeColumn current = queue.poll();
            columns.computeIfAbsent(current.column, key -> new ArrayList<>()).add(current.node.val);
            if (current.node.left != null) {
                queue.add(new NodeColumn(current.node.left, current.column - 1));
            }
            if (current.node.right != null) {
                queue.add(new NodeColumn(current.node.right, current.column + 1));
            }
        }
        result.addAll(columns.values());
        return result;
    }

    private static void addLeftBoundary(TreeNode node, List<Integer> result) {
        TreeNode current = node;
        while (current != null) {
            if (!isLeaf(current)) {
                result.add(current.val);
            }
            current = current.left != null ? current.left : current.right;
        }
    }

    private static void addRightBoundary(TreeNode node, List<Integer> rightBoundary) {
        TreeNode current = node;
        while (current != null) {
            if (!isLeaf(current)) {
                rightBoundary.add(current.val);
            }
            current = current.right != null ? current.right : current.left;
        }
    }

    private static void addLeaves(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        if (isLeaf(node)) {
            result.add(node.val);
            return;
        }
        addLeaves(node.left, result);
        addLeaves(node.right, result);
    }

    private static boolean isLeaf(TreeNode node) {
        return node.left == null && node.right == null;
    }

    private static final class NodeColumn {

        private final TreeNode node;
        private final int column;

        private NodeColumn(TreeNode node, int column) {
            this.node = node;
            this.column = column;
        }
    }
}
