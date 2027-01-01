package com.dsa.stage11.bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidateBst {

    public boolean isValidBst(BinarySearchTree tree) {
        if (tree == null) {
            throw new IllegalArgumentException("Tree must not be null");
        }
        return isValidBst(tree.root());
    }

    public boolean isValidBst(BSTNode root) {
        return isValidBst(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValidBst(BSTNode node, long lowerExclusive, long upperExclusive) {
        if (node == null) {
            return true;
        }
        if (node.key <= lowerExclusive || node.key >= upperExclusive) {
            return false;
        }
        return isValidBst(node.left, lowerExclusive, node.key)
                && isValidBst(node.right, node.key, upperExclusive);
    }

    public boolean isValidBstIterative(BinarySearchTree tree) {
        if (tree == null) {
            throw new IllegalArgumentException("Tree must not be null");
        }
        return isValidBstIterative(tree.root());
    }

    public boolean isValidBstIterative(BSTNode root) {
        if (root == null) {
            return true;
        }
        Deque<Bounds> stack = new ArrayDeque<>();
        stack.push(new Bounds(root, Long.MIN_VALUE, Long.MAX_VALUE));
        while (!stack.isEmpty()) {
            Bounds bounds = stack.pop();
            BSTNode node = bounds.node;
            if (node.key <= bounds.lowerExclusive || node.key >= bounds.upperExclusive) {
                return false;
            }
            if (node.left != null) {
                stack.push(new Bounds(node.left, bounds.lowerExclusive, node.key));
            }
            if (node.right != null) {
                stack.push(new Bounds(node.right, node.key, bounds.upperExclusive));
            }
        }
        return true;
    }

    public boolean isValidBstViaInorder(BinarySearchTree tree) {
        if (tree == null) {
            throw new IllegalArgumentException("Tree must not be null");
        }
        return isValidBstViaInorder(tree.root());
    }

    public boolean isValidBstViaInorder(BSTNode root) {
        Deque<BSTNode> stack = new ArrayDeque<>();
        BSTNode current = root;
        boolean hasPrevious = false;
        int previous = 0;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            if (hasPrevious && current.key <= previous) {
                return false;
            }
            hasPrevious = true;
            previous = current.key;
            current = current.right;
        }
        return true;
    }

    private static final class Bounds {

        private final BSTNode node;
        private final long lowerExclusive;
        private final long upperExclusive;

        private Bounds(BSTNode node, long lowerExclusive, long upperExclusive) {
            this.node = node;
            this.lowerExclusive = lowerExclusive;
            this.upperExclusive = upperExclusive;
        }
    }
}
