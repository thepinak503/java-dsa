package com.dsa.stage02.inheritance;

public class Manager extends Employee {
    private final double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        if (bonus < 0 || Double.isNaN(bonus) || Double.isInfinite(bonus)) {
            throw new IllegalArgumentException("Bonus must be a non-negative finite number");
        }
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public String role() {
        return "Manager";
    }

    @Override
    public double totalPay() {
        return getBaseSalary() + bonus;
    }
}
