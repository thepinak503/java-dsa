package com.dsa.stage18.patterns;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class AhoCorasick {
    static class Node {
        Node[] next = new Node[26];
        Node fail;
        List<Integer> output = new ArrayList<>();
    }
    private final Node root = new Node();
    public void insert(String word, int id) {
        Node node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.next[idx] == null) node.next[idx] = new Node();
            node = node.next[idx];
        }
        node.output.add(id);
    }
    public void buildFailureLinks() {
        Queue<Node> q = new ArrayDeque<>();
        root.fail = root;
        for (int i = 0; i < 26; i++) {
            if (root.next[i] != null) {
                root.next[i].fail = root;
                q.add(root.next[i]);
            } else {
                root.next[i] = root;
            }
        }
        while (!q.isEmpty()) {
            Node node = q.poll();
            for (int c = 0; c < 26; c++) {
                Node child = node.next[c];
                if (child != null) {
                    child.fail = node.fail.next[c];
                    child.output.addAll(child.fail.output);
                    q.add(child);
                } else {
                    node.next[c] = node.fail.next[c];
                }
            }
        }
    }
    public List<Integer> search(String text) {
        List<Integer> res = new ArrayList<>();
        Node node = root;
        for (char c : text.toCharArray()) {
            int idx = c - 'a';
            node = node.next[idx];
            res.addAll(node.output);
        }
        return res;
    }
}