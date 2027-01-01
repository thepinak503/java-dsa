package com.dsa.stage20.generics;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WildcardUtilsTest {

    @Test
    void copyAppendsSourceElementsInOrder() {
        List<Object> destination = new ArrayList<>();
        destination.add("prefix");
        List<Integer> source = List.of(1, 2, 3);
        WildcardUtils.copy(destination, source);
        assertEquals(List.of("prefix", 1, 2, 3), destination);
    }

    @Test
    void copyAcceptsSupertypeDestinationAndSubtypeSource() {
        List<Number> destination = new ArrayList<>();
        List<Integer> source = List.of(-5, 0, 5);
        WildcardUtils.copy(destination, source);
        assertEquals(List.of(-5, 0, 5), destination);
    }

    @Test
    void copyHandlesEmptySourceAndEmptyDestination() {
        List<String> destination = new ArrayList<>(List.of("existing"));
        WildcardUtils.copy(destination, List.<String>of());
        assertEquals(List.of("existing"), destination);

        List<String> emptyDestination = new ArrayList<>();
        WildcardUtils.copy(emptyDestination, List.of("single"));
        assertEquals(List.of("single"), emptyDestination);
    }

    @Test
    void copyRejectsInvalidArguments() {
        List<String> values = new ArrayList<>(List.of("a"));
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.copy(null, values));
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.copy(values, null));
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.copy(values, values));
    }

    @Test
    void sumOfNumbersHandlesMixedNumericTypes() {
        List<Number> numbers = List.<Number>of(1, 2.5, -3, 4L);
        assertEquals(4.5, WildcardUtils.sumOfNumbers(numbers), 1e-9);
    }

    @Test
    void sumOfNumbersHandlesEmptySingleAndNegativeLists() {
        assertEquals(0.0, WildcardUtils.sumOfNumbers(List.<Integer>of()), 1e-9);
        assertEquals(-7.0, WildcardUtils.sumOfNumbers(List.of(-7)), 1e-9);
        assertEquals(6.0, WildcardUtils.sumOfNumbers(List.of(1, 2, 3)), 1e-9);
    }

    @Test
    void sumOfNumbersAcceptsDoubleAndZeroValues() {
        assertEquals(0.0, WildcardUtils.sumOfNumbers(List.of(0.0, -0.0)), 1e-9);
        assertEquals(2.25, WildcardUtils.sumOfNumbers(List.of(1.5, 0.75)), 1e-9);
    }

    @Test
    void sumOfNumbersRejectsNullListOrNullElement() {
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.sumOfNumbers(null));
        List<Number> withNull = new ArrayList<>();
        withNull.add(1);
        withNull.add(null);
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.sumOfNumbers(withNull));
    }

    @Test
    void addAllAppendsElementsFromAnyCollection() {
        List<Number> destination = new ArrayList<>();
        destination.add(10);
        Collection<Integer> source = new LinkedHashSet<>(List.of(-1, 0, 5));
        WildcardUtils.addAll(destination, source);
        assertEquals(List.of(10, -1, 0, 5), destination);
    }

    @Test
    void addAllWorksWithObjectDestinationAndStringSource() {
        List<Object> destination = new ArrayList<>();
        WildcardUtils.addAll(destination, List.of("a", "b"));
        assertEquals(List.of("a", "b"), destination);
    }

    @Test
    void addAllHandlesEmptySource() {
        List<String> destination = new ArrayList<>(List.of("keep"));
        WildcardUtils.addAll(destination, List.<String>of());
        assertEquals(List.of("keep"), destination);
    }

    @Test
    void addAllRejectsInvalidArguments() {
        List<String> values = new ArrayList<>(List.of("a"));
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.addAll(null, values));
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.addAll(values, null));
        assertThrows(IllegalArgumentException.class, () -> WildcardUtils.addAll(values, values));
    }
}
