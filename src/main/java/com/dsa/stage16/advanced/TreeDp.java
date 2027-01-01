package com.dsa.stage16.advanced;

import java.util.ArrayList;
import java.util.List;

public class TreeDp {
    public static class TreeNode {
        public int val;
        public List<TreeNode> children = new ArrayList<>();
        public TreeNode(int val) { this.val = val; }
    }
    public static int maxIndependentSet(TreeNode root) {
        if (root == null) return 0;
        int[] res = misHelper(root);
        return Math.max(res[0], res[1]);
    }
    private static int[] misHelper(TreeNode node) {
        int include = node.val;
        int exclude = 0;
        for (TreeNode child : node.children) {
            int[] childRes = misHelper(child);
            include += childRes[1];
            exclude += Math.max(childRes[0], childRes[1]);
        }
        return new int[]{include, exclude};
    }
    public static int minVertexCover(TreeNode root) {
        if (root == null) return 0;
        int[] res = mvcHelper(root);
        return Math.min(res[0], res[1]);
    }
    private static int[] mvcHelper(TreeNode node) {
        int include = 1;
        int exclude = 0;
        for (TreeNode child : node.children) {
            int[] childRes = mvcHelper(child);
            include += Math.min(childRes[0], childRes[1]);
            exclude += childRes[1];
        }
        return new int[]{include, exclude};
    }
    public static int maxPathSumDown(TreeNode root) {
        int[] max = {Integer.MIN_VALUE};
        maxPathSumHelper(root, max);
        return max[0];
    }
    private static int maxPathSumHelper(TreeNode node, int[] max) {
        if (node == null) return 0;
        int maxChild = 0;
        for (TreeNode child : node.children) {
            maxChild = Math.max(maxChild, maxPathSumHelper(child, max));
        }
        max[0] = Math.max(max[0], node.val + Math.max(0, maxChild));
        return node.val + Math.max(0, maxChild);
    }
}