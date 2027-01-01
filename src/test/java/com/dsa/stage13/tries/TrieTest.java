package com.dsa.stage13.tries;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TrieTest {
    @Test
    void insertAndSearch() {
        Trie trie = new Trie();
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
        assertTrue(trie.startsWith("app"));
    }

    @Test
    void searchEmptyTrie() {
        Trie trie = new Trie();
        assertFalse(trie.search("a"));
        assertFalse(trie.startsWith("a"));
    }

    @Test
    void countWordsWithPrefix() {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        trie.insert("application");
        assertEquals(3, trie.countWordsWithPrefix("app"));
        assertEquals(1, trie.countWordsWithPrefix("apple"));
        assertEquals(0, trie.countWordsWithPrefix("bat"));
    }

    @Test
    void deleteWord() {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        assertEquals(2, trie.size());
        trie.delete("apple");
        assertFalse(trie.search("apple"));
        assertTrue(trie.search("app"));
        assertEquals(1, trie.size());
    }

    @Test
    void getAllWordsSorted() {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        trie.insert("bat");
        List<String> words = trie.getAllWords();
        Collections.sort(words);
        assertEquals(List.of("app", "apple", "bat"), words);
    }

    @Test
    void insertNullThrows() {
        Trie trie = new Trie();
        assertThrows(IllegalArgumentException.class, () -> trie.insert(null));
    }
}