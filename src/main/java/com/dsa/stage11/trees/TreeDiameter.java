package com.dsa.stage11.trees;

public class TreeDiameter {

    public static int diameter(TreeNode root) {
        int[] best = new int[1];
        heightWithDiameter(root, best);
        return best[0];
    }

    public static int diameterBrute(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int throughRoot = height(root.left) + height(root.right);
        int leftDiameter = diameterBrute(root.left);
        int rightDiameter = diameterBrute(root.right);
        return Math.max(throughRoot, Math.max(leftDiameter, rightDiameter));
    }

    private static int heightWithDiameter(TreeNode node, int[] best) {
        if (node == null) {
            return 0;
        }
        int leftHeight = heightWithDiameter(node.left, best);
        int rightHeight = heightWithDiameter(node.right, best);
        if (leftHeight + rightHeight > best[0]) {
            best[0] = leftHeight + rightHeight;
        }
        return Math.max(leftHeight, rightHeight) + 1;
    }

    private static int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return Math.max(height(node.left), height(node.right)) + 1;
    }
}
