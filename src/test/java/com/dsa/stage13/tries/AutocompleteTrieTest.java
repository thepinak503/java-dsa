package com.dsa.stage13.tries;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AutocompleteTrieTest {
    @Test
    void suggestions() {
        AutocompleteTrie trie = new AutocompleteTrie();
        trie.insert("apple");
        trie.insert("app");
        trie.insert("application");
        trie.insert("bat");
        List<String> result = trie.suggestions("app");
        assertEquals(List.of("app", "apple", "application"), result);
    }

    @Test
    void noSuggestionsForMissingPrefix() {
        AutocompleteTrie trie = new AutocompleteTrie();
        trie.insert("apple");
        assertEquals(List.of(), trie.suggestions("bat"));
    }

    @Test
    void suggestionsSorted() {
        AutocompleteTrie trie = new AutocompleteTrie();
        trie.insert("zebra");
        trie.insert("apple");
        trie.insert("banana");
        List<String> result = trie.suggestions("a");
        assertEquals(List.of("apple"), result);
        List<String> all = trie.suggestions("");
        assertEquals(List.of("apple", "banana", "zebra"), all);
    }

    @Test
    void size() {
        AutocompleteTrie trie = new AutocompleteTrie();
        assertEquals(0, trie.size());
        trie.insert("apple");
        assertEquals(1, trie.size());
        trie.insert("app");
        assertEquals(2, trie.size());
    }
}