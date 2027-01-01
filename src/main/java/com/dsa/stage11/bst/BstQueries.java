package com.dsa.stage11.bst;

import java.util.NoSuchElementException;

public class BstQueries {

    public int minimum(BinarySearchTree tree) {
        BSTNode current = requireRoot(tree);
        while (current.left != null) {
            current = current.left;
        }
        return current.key;
    }

    public int maximum(BinarySearchTree tree) {
        BSTNode current = requireRoot(tree);
        while (current.right != null) {
            current = current.right;
        }
        return current.key;
    }

    public Integer floor(BinarySearchTree tree, int value) {
        BSTNode current = rootOrNull(tree);
        Integer result = null;
        while (current != null) {
            if (current.key == value) {
                return current.key;
            }
            if (current.key < value) {
                result = current.key;
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return result;
    }

    public Integer ceil(BinarySearchTree tree, int value) {
        BSTNode current = rootOrNull(tree);
        Integer result = null;
        while (current != null) {
            if (current.key == value) {
                return current.key;
            }
            if (current.key > value) {
                result = current.key;
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return result;
    }

    public Integer predecessor(BinarySearchTree tree, int value) {
        BSTNode current = rootOrNull(tree);
        Integer result = null;
        while (current != null) {
            if (current.key < value) {
                result = current.key;
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return result;
    }

    public Integer successor(BinarySearchTree tree, int value) {
        BSTNode current = rootOrNull(tree);
        Integer result = null;
        while (current != null) {
            if (current.key > value) {
                result = current.key;
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return result;
    }

    private BSTNode requireRoot(BinarySearchTree tree) {
        BSTNode root = rootOrNull(tree);
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        return root;
    }

    private BSTNode rootOrNull(BinarySearchTree tree) {
        if (tree == null) {
            throw new IllegalArgumentException("Tree must not be null");
        }
        return tree.root();
    }
}
