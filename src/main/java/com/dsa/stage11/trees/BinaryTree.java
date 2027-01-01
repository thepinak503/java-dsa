package com.dsa.stage11.trees;

import java.util.ArrayList;
import java.util.List;

public class BinaryTree {

    public TreeNode root;

    public BinaryTree() {
    }

    public BinaryTree(TreeNode root) {
        this.root = root;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public static BinaryTree buildFromLevelOrder(Integer[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        BinaryTree tree = new BinaryTree();
        if (values.length == 0) {
            return tree;
        }
        if (values[0] == null) {
            throw new IllegalArgumentException("Root value must not be null");
        }
        tree.root = new TreeNode(values[0]);
        List<TreeNode> queue = new ArrayList<>();
        queue.add(tree.root);
        int head = 0;
        int index = 1;
        while (head < queue.size() && index < values.length) {
            TreeNode parent = queue.get(head++);
            if (index < values.length) {
                Integer leftValue = values[index++];
                if (leftValue != null) {
                    parent.left = new TreeNode(leftValue);
                    queue.add(parent.left);
                }
            }
            if (index < values.length) {
                Integer rightValue = values[index++];
                if (rightValue != null) {
                    parent.right = new TreeNode(rightValue);
                    queue.add(parent.right);
                }
            }
        }
        return tree;
    }

    public void insert(int value) {
        TreeNode newNode = new TreeNode(value);
        if (root == null) {
            root = newNode;
            return;
        }
        List<TreeNode> queue = new ArrayList<>();
        queue.add(root);
        int head = 0;
        while (head < queue.size()) {
            TreeNode node = queue.get(head++);
            if (node.left == null) {
                node.left = newNode;
                return;
            }
            queue.add(node.left);
            if (node.right == null) {
                node.right = newNode;
                return;
            }
            queue.add(node.right);
        }
    }

    public static List<Integer> toLevelOrder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        List<TreeNode> queue = new ArrayList<>();
        queue.add(root);
        int head = 0;
        while (head < queue.size()) {
            TreeNode node = queue.get(head++);
            if (node == null) {
                result.add(null);
                continue;
            }
            result.add(node.val);
            queue.add(node.left);
            queue.add(node.right);
        }
        while (!result.isEmpty() && result.get(result.size() - 1) == null) {
            result.remove(result.size() - 1);
        }
        return result;
    }
}
