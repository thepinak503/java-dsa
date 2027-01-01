package com.dsa.stage13.tries;

public class TrieNode {
    public final TrieNode[] children = new TrieNode[26];
    public boolean isEndOfWord;
    public int wordCount;
    public int prefixCount;

    public TrieNode() {
        this.isEndOfWord = false;
        this.wordCount = 0;
        this.prefixCount = 0;
    }
}