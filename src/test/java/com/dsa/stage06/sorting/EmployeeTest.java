package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EmployeeTest {

    @Test
    void storesNameAndSalary() {
        Employee employee = new Employee("Alice", 95000);
        assertEquals("Alice", employee.getName());
        assertEquals(95000, employee.getSalary());
    }

    @Test
    void allowsZeroSalary() {
        Employee employee = new Employee("Intern", 0);
        assertEquals(0, employee.getSalary());
    }

    @Test
    void rejectsInvalidName() {
        assertThrows(IllegalArgumentException.class, () -> new Employee(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new Employee("", 100));
        assertThrows(IllegalArgumentException.class, () -> new Employee("   ", 100));
    }

    @Test
    void rejectsNegativeSalary() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Alice", -1));
        assertThrows(IllegalArgumentException.class, () -> new Employee("Alice", Integer.MIN_VALUE));
    }

    @Test
    void equalityUsesNameAndSalary() {
        Employee first = new Employee("Bob", 50000);
        Employee same = new Employee("Bob", 50000);
        Employee differentSalary = new Employee("Bob", 50001);
        Employee differentName = new Employee("Bobby", 50000);
        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, differentSalary);
        assertNotEquals(first, differentName);
        assertNotEquals(first, null);
        assertNotEquals(first, "Bob");
    }

    @Test
    void toStringIncludesNameAndSalary() {
        String text = new Employee("Carol", 70000).toString();
        assertTrue(text.contains("Carol"));
        assertTrue(text.contains("70000"));
    }
}
