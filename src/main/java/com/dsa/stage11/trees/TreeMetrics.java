package com.dsa.stage11.trees;

public class TreeMetrics {

    public static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(height(root.left), height(root.right)) + 1;
    }

    public static int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return countNodes(root.left) + countNodes(root.right) + 1;
    }

    public static int countLeaves(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        return countLeaves(root.left) + countLeaves(root.right);
    }

    public static int countAtLevel(TreeNode root, int level) {
        if (level < 0) {
            throw new IllegalArgumentException("Level must not be negative");
        }
        return countAtLevelFrom(root, level);
    }

    private static int countAtLevelFrom(TreeNode node, int remaining) {
        if (node == null) {
            return 0;
        }
        if (remaining == 0) {
            return 1;
        }
        return countAtLevelFrom(node.left, remaining - 1)
                + countAtLevelFrom(node.right, remaining - 1);
    }
}
