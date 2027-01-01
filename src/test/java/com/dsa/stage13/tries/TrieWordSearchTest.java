package com.dsa.stage13.tries;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TrieWordSearchTest {
    @Test
    void findWordsInBoard() {
        TrieWordSearch search = new TrieWordSearch();
        char[][] board = {
            {'o','a','a','n'},
            {'e','t','a','e'},
            {'i','h','k','r'},
            {'i','f','l','v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};
        List<String> found = search.findWords(board, words);
        Collections.sort(found);
        assertEquals(List.of("eat", "oath"), found);
    }

    @Test
    void emptyBoard() {
        TrieWordSearch search = new TrieWordSearch();
        char[][] board = {};
        assertEquals(List.of(), search.findWords(board, new String[]{"a"}));
    }

    @Test
    void noWordsFound() {
        TrieWordSearch search = new TrieWordSearch();
        char[][] board = {{'a', 'b'}, {'c', 'd'}};
        assertEquals(List.of(), search.findWords(board, new String[]{"xyz"}));
    }
}