package com.dsa.stage13.tries;

import java.util.HashSet;
import java.util.Set;

public class TrieCommonPrefix {
    private TrieNode root = new TrieNode();
    private final Set<String> uniqueWords = new HashSet<>();

    public void insert(String word) {
        if (word == null) return;
        if (!uniqueWords.add(word)) return;
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
        node.isEndOfWord = true;
    }

    public String longestCommonPrefix(String[] words) {
        if (words == null || words.length == 0) return "";
        if (words.length == 1) return words[0] != null ? words[0] : "";
        
        // Reset state for each call
        root = new TrieNode();
        uniqueWords.clear();
        
        for (String word : words) {
            if (word == null || word.isEmpty()) return "";
            insert(word);
        }
        if (uniqueWords.size() == 1) {
            return uniqueWords.iterator().next();
        }
        StringBuilder prefix = new StringBuilder();
        TrieNode node = root;
        while (true) {
            int childCount = 0;
            int childIndex = -1;
            for (int i = 0; i < 26; i++) {
                if (node.children[i] != null) {
                    childCount++;
                    childIndex = i;
                }
            }
            if (childCount != 1 || node.isEndOfWord) break;
            prefix.append((char) ('a' + childIndex));
            node = node.children[childIndex];
        }
        return prefix.toString();
    }
}