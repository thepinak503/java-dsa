package com.dsa.stage02.constructors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BookTest {
    @Test
    void singleArgumentConstructorUsesDefaults() {
        Book book = new Book("Clean Code");
        assertEquals("Clean Code", book.getTitle());
        assertEquals("Unknown", book.getAuthor());
        assertEquals(0.0, book.getPrice());
    }

    @Test
    void twoArgumentConstructorSetsZeroPrice() {
        Book book = new Book("Effective Java", "Joshua Bloch");
        assertEquals("Effective Java", book.getTitle());
        assertEquals("Joshua Bloch", book.getAuthor());
        assertEquals(0.0, book.getPrice());
    }

    @Test
    void threeArgumentConstructorSetsAllFields() {
        Book book = new Book("Java Concurrency", "Brian Goetz", 54.5);
        assertEquals("Java Concurrency", book.getTitle());
        assertEquals("Brian Goetz", book.getAuthor());
        assertEquals(54.5, book.getPrice());
        assertEquals("Java Concurrency by Brian Goetz costs 54.5", book.summary());
    }

    @Test
    void zeroPriceIsAllowed() {
        Book book = new Book("Free Guide", "Author", 0.0);
        assertEquals(0.0, book.getPrice());
    }

    @Test
    void invalidTitleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Book(null));
        assertThrows(IllegalArgumentException.class, () -> new Book(""));
        assertThrows(IllegalArgumentException.class, () -> new Book("   "));
        assertThrows(IllegalArgumentException.class, () -> new Book(null, "Author", 10.0));
    }

    @Test
    void invalidAuthorIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Book("Title", ""));
        assertThrows(IllegalArgumentException.class, () -> new Book("Title", "   "));
    }

    @Test
    void invalidPriceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Book("Title", "Author", -1.0));
        assertThrows(IllegalArgumentException.class, () -> new Book("Title", "Author", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Book("Title", "Author", Double.POSITIVE_INFINITY));
    }
}
