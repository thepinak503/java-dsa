package com.dsa.stage13.tries;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class XorTrieTest {
    @Test
    void maxXorWith() {
        XorTrie trie = new XorTrie();
        trie.insert(3);
        trie.insert(10);
        trie.insert(5);
        trie.insert(25);
        trie.insert(2);
        trie.insert(8);
        assertEquals(28, trie.maxXorWith(5));
    }

    @Test
    void maxPairXor() {
        XorTrie trie = new XorTrie();
        int[] nums = {3, 10, 5, 25, 2, 8};
        assertEquals(28, trie.maxPairXor(nums));
    }

    @Test
    void singleElement() {
        XorTrie trie = new XorTrie();
        assertEquals(0, trie.maxPairXor(new int[]{5}));
    }

    @Test
    void emptyArray() {
        XorTrie trie = new XorTrie();
        assertEquals(0, trie.maxPairXor(new int[]{}));
    }
}