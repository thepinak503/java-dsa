package com.dsa.stage11.bst;

import java.util.NoSuchElementException;

public class BstLca {

    public int lowestCommonAncestor(BinarySearchTree tree, int first, int second) {
        if (tree == null) {
            throw new IllegalArgumentException("Tree must not be null");
        }
        if (tree.isEmpty()) {
            throw new NoSuchElementException("Tree is empty");
        }
        if (!tree.contains(first) || !tree.contains(second)) {
            throw new NoSuchElementException("Both values must exist in the tree");
        }
        BSTNode current = tree.root();
        while (current != null) {
            if (first < current.key && second < current.key) {
                current = current.left;
            } else if (first > current.key && second > current.key) {
                current = current.right;
            } else {
                return current.key;
            }
        }
        throw new NoSuchElementException("Values not found");
    }
}
