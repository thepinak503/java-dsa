package com.dsa.stage06.sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ObjectSorting {

    public static final Comparator<Employee> BY_NAME = Comparator.comparing(Employee::getName);

    public static final Comparator<Employee> BY_SALARY_DESCENDING =
            Comparator.comparingInt(Employee::getSalary).reversed();

    public static final Comparator<Employee> BY_SALARY_DESCENDING_THEN_NAME =
            BY_SALARY_DESCENDING.thenComparing(BY_NAME);

    private ObjectSorting() {
    }

    public static List<Employee> sortByName(List<Employee> employees) {
        return sortedCopy(employees, BY_NAME);
    }

    public static List<Employee> sortBySalaryDescending(List<Employee> employees) {
        return sortedCopy(employees, BY_SALARY_DESCENDING);
    }

    public static List<Employee> sortBySalaryDescendingThenName(List<Employee> employees) {
        return sortedCopy(employees, BY_SALARY_DESCENDING_THEN_NAME);
    }

    private static List<Employee> sortedCopy(List<Employee> employees, Comparator<Employee> comparator) {
        if (employees == null) {
            throw new IllegalArgumentException("employees must not be null");
        }
        List<Employee> copy = new ArrayList<>(employees.size());
        for (Employee employee : employees) {
            if (employee == null) {
                throw new IllegalArgumentException("employees must not contain null");
            }
            copy.add(employee);
        }
        copy.sort(comparator);
        return copy;
    }
}
