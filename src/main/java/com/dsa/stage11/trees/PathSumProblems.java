package com.dsa.stage11.trees;

import java.util.ArrayList;
import java.util.List;

public class PathSumProblems {

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        return hasPathSum(root, (long) targetSum);
    }

    public static List<List<Integer>> allRootToLeafPaths(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        List<Integer> current = new ArrayList<>();
        collectPaths(root, current, result);
        return result;
    }

    public static int maxPathSum(TreeNode root) {
        if (root == null) {
            throw new IllegalArgumentException("Root must not be null");
        }
        int[] best = new int[] { Integer.MIN_VALUE };
        maxGain(root, best);
        return best[0];
    }

    private static boolean hasPathSum(TreeNode node, long remaining) {
        if (node == null) {
            return false;
        }
        if (node.left == null && node.right == null) {
            return node.val == remaining;
        }
        return hasPathSum(node.left, remaining - node.val)
                || hasPathSum(node.right, remaining - node.val);
    }

    private static void collectPaths(TreeNode node, List<Integer> current, List<List<Integer>> result) {
        current.add(node.val);
        if (node.left == null && node.right == null) {
            result.add(new ArrayList<>(current));
        } else {
            if (node.left != null) {
                collectPaths(node.left, current, result);
            }
            if (node.right != null) {
                collectPaths(node.right, current, result);
            }
        }
        current.remove(current.size() - 1);
    }

    private static int maxGain(TreeNode node, int[] best) {
        if (node == null) {
            return 0;
        }
        int leftGain = Math.max(0, maxGain(node.left, best));
        int rightGain = Math.max(0, maxGain(node.right, best));
        int throughNode = node.val + leftGain + rightGain;
        if (throughNode > best[0]) {
            best[0] = throughNode;
        }
        return node.val + Math.max(leftGain, rightGain);
    }
}
