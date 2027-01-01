package com.dsa.stage13.tries;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WordDictionaryTest {
    @Test
    void addAndSearch() {
        WordDictionary dict = new WordDictionary();
        dict.addWord("bad");
        dict.addWord("dad");
        dict.addWord("mad");
        assertTrue(dict.search("bad"));
        assertTrue(dict.search("dad"));
        assertTrue(dict.search("mad"));
        assertFalse(dict.search("pad"));
    }

    @Test
    void wildcardSearch() {
        WordDictionary dict = new WordDictionary();
        dict.addWord("bad");
        dict.addWord("dad");
        dict.addWord("mad");
        assertTrue(dict.search(".ad"));
        assertTrue(dict.search("b.."));
        assertTrue(dict.search(".a."));
    }

    @Test
    void emptyDictionary() {
        WordDictionary dict = new WordDictionary();
        assertFalse(dict.search("any"));
    }

    @Test
    void getAllWords() {
        WordDictionary dict = new WordDictionary();
        dict.addWord("apple");
        dict.addWord("app");
        List<String> words = dict.getAllWords();
        Collections.sort(words);
        assertEquals(List.of("app", "apple"), words);
    }
}