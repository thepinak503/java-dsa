package com.dsa.stage11.bst;

public class BalancedBstBuilder {

    public BSTNode sortedArrayToBst(int[] sorted) {
        if (sorted == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] <= sorted[i - 1]) {
                throw new IllegalArgumentException("Array must be strictly increasing");
            }
        }
        return build(sorted, 0, sorted.length - 1);
    }

    private BSTNode build(int[] sorted, int low, int high) {
        if (low > high) {
            return null;
        }
        int mid = low + (high - low) / 2;
        BSTNode node = new BSTNode(sorted[mid]);
        node.left = build(sorted, low, mid - 1);
        node.right = build(sorted, mid + 1, high);
        return node;
    }

    public int height(BSTNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public boolean isHeightBalanced(BSTNode root) {
        return checkHeight(root) != -1;
    }

    private int checkHeight(BSTNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = checkHeight(node.left);
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = checkHeight(node.right);
        if (rightHeight == -1) {
            return -1;
        }
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
