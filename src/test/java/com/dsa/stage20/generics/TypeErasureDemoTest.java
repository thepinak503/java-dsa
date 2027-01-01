package com.dsa.stage20.generics;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TypeErasureDemoTest {

    @Test
    void listsWithDifferentTypeArgumentsEraseToSameClass() {
        assertTrue(TypeErasureDemo.listsEraseToSameClass());
    }

    @Test
    void parameterizedListsShareRuntimeClass() {
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();
        assertTrue(TypeErasureDemo.shareRuntimeClass(strings, integers));
    }

    @Test
    void differentCollectionImplementationsHaveDifferentRuntimeClasses() {
        assertFalse(TypeErasureDemo.shareRuntimeClass(new ArrayList<String>(), new LinkedList<String>()));
    }

    @Test
    void collectionInstanceAndArrayHaveDifferentRuntimeClasses() {
        assertFalse(TypeErasureDemo.shareRuntimeClass(new ArrayList<String>(), new String[0]));
    }

    @Test
    void runtimeClassNameReturnsFullyQualifiedClassName() {
        assertEquals("java.util.ArrayList", TypeErasureDemo.runtimeClassName(new ArrayList<String>()));
        assertEquals("java.util.LinkedList", TypeErasureDemo.runtimeClassName(new LinkedList<Integer>()));
    }

    @Test
    void runtimeClassHelpersRejectNullArguments() {
        List<String> values = new ArrayList<>();
        assertThrows(IllegalArgumentException.class, () -> TypeErasureDemo.shareRuntimeClass(null, values));
        assertThrows(IllegalArgumentException.class, () -> TypeErasureDemo.shareRuntimeClass(values, null));
        assertThrows(IllegalArgumentException.class, () -> TypeErasureDemo.runtimeClassName(null));
    }

    @Test
    void rawListAcceptsHeterogeneousElements() {
        assertTrue(TypeErasureDemo.rawListAcceptsHeterogeneousElements());
    }

    @Test
    void rawListAllowsWrongTypeInsertionAndFailsOnRetrieval() {
        assertThrows(ClassCastException.class, TypeErasureDemo::rawListWrongTypeRetrieval);
    }

    @Test
    void parameterizedListReturnsStoredElements() {
        List<String> values = TypeErasureDemo.parameterizedListPreservesElements();
        assertEquals(List.of("alpha"), values);
        assertEquals("alpha", values.get(0));
    }
}
