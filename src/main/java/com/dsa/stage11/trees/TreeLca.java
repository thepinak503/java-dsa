package com.dsa.stage11.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TreeLca {

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || p == null || q == null) {
            throw new IllegalArgumentException("Root, p and q must not be null");
        }
        Map<TreeNode, TreeNode> parentByNode = new HashMap<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        parentByNode.put(root, null);
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.left != null) {
                parentByNode.put(node.left, node);
                queue.add(node.left);
            }
            if (node.right != null) {
                parentByNode.put(node.right, node);
                queue.add(node.right);
            }
        }
        if (!parentByNode.containsKey(p) || !parentByNode.containsKey(q)) {
            throw new IllegalArgumentException("Both nodes must belong to the tree");
        }
        Set<TreeNode> ancestors = new HashSet<>();
        TreeNode current = p;
        while (current != null) {
            ancestors.add(current);
            current = parentByNode.get(current);
        }
        current = q;
        while (current != null) {
            if (ancestors.contains(current)) {
                return current;
            }
            current = parentByNode.get(current);
        }
        return null;
    }

    public static TreeNode lcaViaPathsBrute(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || p == null || q == null) {
            throw new IllegalArgumentException("Root, p and q must not be null");
        }
        List<TreeNode> pathToP = new ArrayList<>();
        List<TreeNode> pathToQ = new ArrayList<>();
        if (!findPath(root, p, pathToP) || !findPath(root, q, pathToQ)) {
            throw new IllegalArgumentException("Both nodes must belong to the tree");
        }
        TreeNode lca = null;
        int limit = Math.min(pathToP.size(), pathToQ.size());
        for (int i = 0; i < limit; i++) {
            if (pathToP.get(i) != pathToQ.get(i)) {
                break;
            }
            lca = pathToP.get(i);
        }
        return lca;
    }

    private static boolean findPath(TreeNode node, TreeNode target, List<TreeNode> path) {
        if (node == null) {
            return false;
        }
        path.add(node);
        if (node == target) {
            return true;
        }
        if (findPath(node.left, target, path) || findPath(node.right, target, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }
}
