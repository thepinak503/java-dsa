package com.dsa.stage11.bst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;

public class BinarySearchTree {

    private BSTNode root;
    private int size;

    public boolean insert(int value) {
        if (root == null) {
            root = new BSTNode(value);
            size++;
            return true;
        }
        BSTNode current = root;
        while (true) {
            if (value == current.key) {
                return false;
            }
            if (value < current.key) {
                if (current.left == null) {
                    current.left = new BSTNode(value);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new BSTNode(value);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    public boolean contains(int value) {
        BSTNode current = root;
        while (current != null) {
            if (value == current.key) {
                return true;
            }
            current = value < current.key ? current.left : current.right;
        }
        return false;
    }

    public boolean delete(int value) {
        if (!contains(value)) {
            return false;
        }
        root = deleteNode(root, value);
        size--;
        return true;
    }

    private BSTNode deleteNode(BSTNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.key) {
            node.left = deleteNode(node.left, value);
            return node;
        }
        if (value > node.key) {
            node.right = deleteNode(node.right, value);
            return node;
        }
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }
        int successorKey = minKey(node.right);
        node.key = successorKey;
        node.right = deleteNode(node.right, successorKey);
        return node;
    }

    private int minKey(BSTNode node) {
        BSTNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current.key;
    }

    public int min() {
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        return minKey(root);
    }

    public int max() {
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        BSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.key;
    }

    public List<Integer> inorderList() {
        List<Integer> result = new ArrayList<>();
        Deque<BSTNode> stack = new ArrayDeque<>();
        BSTNode current = root;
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

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int height() {
        return heightOf(root);
    }

    private int heightOf(BSTNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightOf(node.left), heightOf(node.right));
    }

    BSTNode root() {
        return root;
    }
}
