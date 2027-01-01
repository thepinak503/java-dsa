package com.dsa.stage13.tries;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AutocompleteTrie {
    private final TrieNode root = new TrieNode();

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
        }
    }

    public List<String> suggestions(String prefix) {
        if (prefix == null) return Collections.emptyList();
        TrieNode node = root;
        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) return Collections.emptyList();
            node = node.children[idx];
        }
        List<String> result = new ArrayList<>();
        collectSuggestions(node, new StringBuilder(prefix), result);
        Collections.sort(result);
        return result;
    }

    private void collectSuggestions(TrieNode node, StringBuilder prefix, List<String> result) {
        if (node.isEndOfWord) {
            result.add(prefix.toString());
        }
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                prefix.append((char) ('a' + i));
                collectSuggestions(node.children[i], prefix, result);
                prefix.deleteCharAt(prefix.length() - 1);
            }
        }
    }

    public int size() {
        return countWords(root);
    }

    private int countWords(TrieNode node) {
        int count = node.isEndOfWord ? 1 : 0;
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                count += countWords(node.children[i]);
            }
        }
        return count;
    }
}