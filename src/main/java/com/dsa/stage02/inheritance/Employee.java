package com.dsa.stage02.inheritance;

public class Employee {
    private final String name;
    private final double baseSalary;

    public Employee(String name, double baseSalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        if (baseSalary < 0 || Double.isNaN(baseSalary) || Double.isInfinite(baseSalary)) {
            throw new IllegalArgumentException("Base salary must be a non-negative finite number");
        }
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public String role() {
        return "Employee";
    }

    public double totalPay() {
        return baseSalary;
    }

    public String describe() {
        return role() + " " + name + " earns " + totalPay();
    }
}
