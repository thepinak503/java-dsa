package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ObjectSortingTest {

    private final Employee alice = new Employee("Alice", 90000);
    private final Employee bob = new Employee("Bob", 120000);
    private final Employee carol = new Employee("Carol", 120000);
    private final Employee dave = new Employee("Dave", 80000);
    private final Employee eve = new Employee("Eve", 120000);
    private final Employee frank = new Employee("Frank", 90000);

    @Test
    void sortsByNameAscending() {
        List<Employee> input = List.of(frank, carol, alice, eve, bob, dave);
        List<Employee> result = ObjectSorting.sortByName(input);
        assertEquals(Arrays.asList(alice, bob, carol, dave, eve, frank), result);
    }

    @Test
    void sortsBySalaryDescendingAndKeepsTieOrder() {
        List<Employee> input = List.of(carol, alice, bob, dave, eve, frank);
        List<Employee> result = ObjectSorting.sortBySalaryDescending(input);
        assertEquals(Arrays.asList(carol, bob, eve, alice, frank, dave), result);
    }

    @Test
    void sortsBySalaryDescendingThenByName() {
        List<Employee> input = List.of(carol, alice, bob, dave, eve, frank);
        List<Employee> result = ObjectSorting.sortBySalaryDescendingThenName(input);
        assertEquals(Arrays.asList(bob, carol, eve, alice, frank, dave), result);
    }

    @Test
    void breaksBothKeysTiesByOriginalOrder() {
        Employee first = new Employee("Bob", 100);
        Employee second = new Employee("Amy", 100);
        Employee third = new Employee("Bob", 100);
        List<Employee> result = ObjectSorting.sortBySalaryDescendingThenName(List.of(first, second, third));
        assertEquals(Arrays.asList(second, first, third), result);
    }

    @Test
    void handlesEmptyAndSingleEmployeeLists() {
        List<Employee> empty = List.of();
        assertTrue(ObjectSorting.sortByName(empty).isEmpty());
        assertTrue(ObjectSorting.sortBySalaryDescending(empty).isEmpty());
        assertTrue(ObjectSorting.sortBySalaryDescendingThenName(empty).isEmpty());
        List<Employee> single = List.of(alice);
        assertEquals(single, ObjectSorting.sortByName(single));
        assertEquals(single, ObjectSorting.sortBySalaryDescending(single));
        assertEquals(single, ObjectSorting.sortBySalaryDescendingThenName(single));
    }

    @Test
    void doesNotModifyInputList() {
        List<Employee> input = new ArrayList<>(List.of(carol, alice, bob, dave, eve, frank));
        List<Employee> snapshot = new ArrayList<>(input);
        ObjectSorting.sortByName(input);
        ObjectSorting.sortBySalaryDescending(input);
        ObjectSorting.sortBySalaryDescendingThenName(input);
        assertEquals(snapshot, input);
    }

    @Test
    void comparatorsCanBeUsedDirectly() {
        assertTrue(ObjectSorting.BY_NAME.compare(alice, bob) < 0);
        assertTrue(ObjectSorting.BY_SALARY_DESCENDING.compare(bob, alice) < 0);
        assertEquals(0, ObjectSorting.BY_SALARY_DESCENDING.compare(bob, carol));
        assertTrue(ObjectSorting.BY_SALARY_DESCENDING_THEN_NAME.compare(bob, carol) < 0);
        assertTrue(ObjectSorting.BY_SALARY_DESCENDING_THEN_NAME.compare(eve, alice) < 0);
        assertTrue(ObjectSorting.BY_SALARY_DESCENDING_THEN_NAME.compare(alice, bob) > 0);
    }

    @Test
    void handlesNegativeKeyValuesThroughComparators() {
        Employee low = new Employee("Low", 0);
        Employee high = new Employee("High", Integer.MAX_VALUE);
        List<Employee> result = ObjectSorting.sortBySalaryDescending(List.of(low, high));
        assertEquals(Arrays.asList(high, low), result);
    }

    @Test
    void rejectsNullListAndNullElements() {
        assertThrows(IllegalArgumentException.class, () -> ObjectSorting.sortByName(null));
        assertThrows(IllegalArgumentException.class, () -> ObjectSorting.sortBySalaryDescending(null));
        assertThrows(IllegalArgumentException.class, () -> ObjectSorting.sortBySalaryDescendingThenName(null));
        List<Employee> withNull = new ArrayList<>();
        withNull.add(alice);
        withNull.add(null);
        assertThrows(IllegalArgumentException.class, () -> ObjectSorting.sortByName(withNull));
        assertThrows(IllegalArgumentException.class, () -> ObjectSorting.sortBySalaryDescending(withNull));
        assertThrows(IllegalArgumentException.class, () -> ObjectSorting.sortBySalaryDescendingThenName(withNull));
    }
}
