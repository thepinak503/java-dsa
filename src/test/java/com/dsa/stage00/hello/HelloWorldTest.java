package com.dsa.stage00.hello;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HelloWorldTest {

    @Test
    void greetReturnsGreetingForSimpleName() {
        assertEquals("Hello, Alice!", HelloWorld.greet("Alice"));
    }

    @Test
    void greetReturnsGreetingForSingleCharacterName() {
        assertEquals("Hello, A!", HelloWorld.greet("A"));
    }

    @Test
    void greetTrimsSurroundingWhitespace() {
        assertEquals("Hello, Ada!", HelloWorld.greet("  Ada  "));
    }

    @Test
    void greetPreservesInnerSpaces() {
        assertEquals("Hello, Mary Jane!", HelloWorld.greet("Mary Jane"));
    }

    @Test
    void greetTreatsEmptyNameAsWorld() {
        assertEquals("Hello, World!", HelloWorld.greet(""));
    }

    @Test
    void greetTreatsBlankNameAsWorld() {
        assertEquals("Hello, World!", HelloWorld.greet("   "));
    }

    @Test
    void greetRejectsNullName() {
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> HelloWorld.greet(null)
        );
        assertTrue(error.getMessage().contains("name"));
    }
}
