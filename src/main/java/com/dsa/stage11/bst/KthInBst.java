package com.dsa.stage11.bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class KthInBst {

    public int kthSmallest(BinarySearchTree tree, int k) {
        BSTNode current = requireRootForK(tree, k);
        Deque<BSTNode> stack = new ArrayDeque<>();
        int count = 0;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            count++;
            if (count == k) {
                return current.key;
            }
            current = current.right;
        }
        throw new IllegalStateException("Tree size changed during traversal");
    }

    public int kthLargest(BinarySearchTree tree, int k) {
        BSTNode current = requireRootForK(tree, k);
        Deque<BSTNode> stack = new ArrayDeque<>();
        int count = 0;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.right;
            }
            current = stack.pop();
            count++;
            if (count == k) {
                return current.key;
            }
            current = current.left;
        }
        throw new IllegalStateException("Tree size changed during traversal");
    }

    private BSTNode requireRootForK(BinarySearchTree tree, int k) {
        if (tree == null) {
            throw new IllegalArgumentException("Tree must not be null");
        }
        if (k < 1 || k > tree.size()) {
            throw new IllegalArgumentException("k must be between 1 and " + tree.size());
        }
        return tree.root();
    }
}
