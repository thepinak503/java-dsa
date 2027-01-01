package com.dsa.stage11.bst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class AVLTree {

    private AvlNode root;
    private int size;

    public boolean insert(int value) {
        if (contains(value)) {
            return false;
        }
        root = insert(root, value);
        size++;
        return true;
    }

    private AvlNode insert(AvlNode node, int value) {
        if (node == null) {
            return new AvlNode(value);
        }
        if (value < node.key) {
            node.left = insert(node.left, value);
        } else if (value > node.key) {
            node.right = insert(node.right, value);
        } else {
            return node;
        }
        return rebalance(node);
    }

    public boolean delete(int value) {
        if (!contains(value)) {
            return false;
        }
        root = delete(root, value);
        size--;
        return true;
    }

    private AvlNode delete(AvlNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.key) {
            node.left = delete(node.left, value);
        } else if (value > node.key) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null || node.right == null) {
                return node.left != null ? node.left : node.right;
            }
            AvlNode successor = leftmost(node.right);
            node.key = successor.key;
            node.right = delete(node.right, successor.key);
        }
        return rebalance(node);
    }

    private AvlNode leftmost(AvlNode node) {
        AvlNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    private AvlNode rebalance(AvlNode node) {
        updateHeight(node);
        int balance = balanceFactor(node);
        if (balance > 1) {
            if (balanceFactor(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        if (balance < -1) {
            if (balanceFactor(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node;
    }

    private AvlNode rotateRight(AvlNode node) {
        AvlNode newRoot = node.left;
        AvlNode middle = newRoot.right;
        newRoot.right = node;
        node.left = middle;
        updateHeight(node);
        updateHeight(newRoot);
        return newRoot;
    }

    private AvlNode rotateLeft(AvlNode node) {
        AvlNode newRoot = node.right;
        AvlNode middle = newRoot.left;
        newRoot.left = node;
        node.right = middle;
        updateHeight(node);
        updateHeight(newRoot);
        return newRoot;
    }

    private void updateHeight(AvlNode node) {
        node.height = 1 + Math.max(heightOf(node.left), heightOf(node.right));
    }

    private int balanceFactor(AvlNode node) {
        return heightOf(node.left) - heightOf(node.right);
    }

    private int heightOf(AvlNode node) {
        return node == null ? 0 : node.height;
    }

    public boolean contains(int value) {
        AvlNode current = root;
        while (current != null) {
            if (value == current.key) {
                return true;
            }
            current = value < current.key ? current.left : current.right;
        }
        return false;
    }

    public List<Integer> inOrder() {
        List<Integer> result = new ArrayList<>();
        Deque<AvlNode> stack = new ArrayDeque<>();
        AvlNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.key);
            current = current.right;
        }
        return result;
    }

    public int height() {
        return root == null ? 0 : root.height;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isBalancedInvariant() {
        return checkInvariant(root) != -1;
    }

    private int checkInvariant(AvlNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = checkInvariant(node.left);
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = checkInvariant(node.right);
        if (rightHeight == -1) {
            return -1;
        }
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        int expectedHeight = 1 + Math.max(leftHeight, rightHeight);
        if (node.height != expectedHeight) {
            return -1;
        }
        return expectedHeight;
    }

    AvlNode root() {
        return root;
    }
}
