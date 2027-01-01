package com.dsa.stage11.trees;

import java.util.ArrayList;
import java.util.List;

public class TreeTypeChecker {

    public static boolean isFull(TreeNode root) {
        if (root == null) {
            return true;
        }
        boolean hasLeft = root.left != null;
        boolean hasRight = root.right != null;
        if (hasLeft != hasRight) {
            return false;
        }
        return isFull(root.left) && isFull(root.right);
    }

    public static boolean isComplete(TreeNode root) {
        if (root == null) {
            return true;
        }
        List<TreeNode> queue = new ArrayList<>();
        queue.add(root);
        int head = 0;
        boolean foundMissing = false;
        while (head < queue.size()) {
            TreeNode node = queue.get(head++);
            if (node == null) {
                foundMissing = true;
                continue;
            }
            if (foundMissing) {
                return false;
            }
            queue.add(node.left);
            queue.add(node.right);
        }
        return true;
    }

    public static boolean isPerfect(TreeNode root) {
        int height = height(root);
        long expectedNodes = (1L << height) - 1;
        return countNodes(root) == expectedNodes;
    }

    public static boolean isBalanced(TreeNode root) {
        return balancedHeight(root) != -1;
    }

    private static int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return Math.max(height(node.left), height(node.right)) + 1;
    }

    private static int countNodes(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return countNodes(node.left) + countNodes(node.right) + 1;
    }

    private static int balancedHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = balancedHeight(node.left);
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = balancedHeight(node.right);
        if (rightHeight == -1) {
            return -1;
        }
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        return Math.max(leftHeight, rightHeight) + 1;
    }
}
