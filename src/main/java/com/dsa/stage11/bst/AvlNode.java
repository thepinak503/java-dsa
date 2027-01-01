package com.dsa.stage11.bst;

public class AvlNode {

    public int key;
    public AvlNode left;
    public AvlNode right;
    public int height;

    public AvlNode(int key) {
        this.key = key;
        this.height = 1;
    }

    public int balanceFactor() {
        return heightOf(left) - heightOf(right);
    }

    private static int heightOf(AvlNode node) {
        return node == null ? 0 : node.height;
    }
}
