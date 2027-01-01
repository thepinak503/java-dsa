package com.dsa.stage13.tries;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TrieCommonPrefixTest {
    @Test
    void longestCommonPrefix() {
        TrieCommonPrefix trie = new TrieCommonPrefix();
        assertEquals("fl", trie.longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
        assertEquals("", trie.longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
        assertEquals("a", trie.longestCommonPrefix(new String[]{"a"}));
        assertEquals("abc", trie.longestCommonPrefix(new String[]{"abc", "abc", "abc"}));
    }

    @Test
    void emptyOrNullInput() {
        TrieCommonPrefix trie = new TrieCommonPrefix();
        assertEquals("", trie.longestCommonPrefix(new String[]{}));
        assertEquals("", trie.longestCommonPrefix(null));
        assertEquals("", trie.longestCommonPrefix(new String[]{"", "abc"}));
    }
}