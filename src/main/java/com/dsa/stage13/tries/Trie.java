package com.dsa.stage13.tries;

import java.util.ArrayList;
import java.util.List;

public class Trie {
    private final TrieNode root = new TrieNode();
    private int size = 0;

    public void insert(String word) {
        if (word == null) throw new IllegalArgumentException("word must not be null");
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
            node.prefixCount++;
        }
        if (!node.isEndOfWord) {
            node.isEndOfWord = true;
            node.wordCount++;
            size++;
        }
    }

    public boolean search(String word) {
        if (word == null) return false;
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) return false;
            node = node.children[idx];
        }
        return node.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        if (prefix == null) return false;
        TrieNode node = root;
        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) return false;
            node = node.children[idx];
        }
        return true;
    }

    public int countWordsWithPrefix(String prefix) {
        if (prefix == null) return 0;
        TrieNode node = root;
        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) return 0;
            node = node.children[idx];
        }
        return node.prefixCount;
    }

    public void delete(String word) {
        if (word == null || !search(word)) return;
        deleteHelper(root, word, 0);
        size--;
    }

    private boolean deleteHelper(TrieNode node, String word, int depth) {
        if (depth == word.length()) {
            if (node.isEndOfWord) {
                node.isEndOfWord = false;
                node.wordCount = 0;
            }
            return node.prefixCount == 0;
        }
        int idx = word.charAt(depth) - 'a';
        TrieNode child = node.children[idx];
        if (child == null) return false;
        boolean shouldDeleteChild = deleteHelper(child, word, depth + 1);
        if (shouldDeleteChild) {
            node.children[idx] = null;
            node.prefixCount--;
            return node.prefixCount == 0 && !node.isEndOfWord;
        }
        node.prefixCount--;
        return false;
    }

    public int size() {
        return size;
    }

    public List<String> getAllWords() {
        List<String> result = new ArrayList<>();
        collectWords(root, new StringBuilder(), result);
        return result;
    }

    private void collectWords(TrieNode node, StringBuilder prefix, List<String> result) {
        if (node.isEndOfWord) {
            result.add(prefix.toString());
        }
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                prefix.append((char) ('a' + i));
                collectWords(node.children[i], prefix, result);
                prefix.deleteCharAt(prefix.length() - 1);
            }
        }
    }
}