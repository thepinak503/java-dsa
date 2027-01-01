package com.dsa.stage02.inheritance;

public class Developer extends Employee {
    private final String language;

    public Developer(String name, double baseSalary, String language) {
        super(name, baseSalary);
        if (language == null || language.isBlank()) {
            throw new IllegalArgumentException("Language must not be blank");
        }
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }

    @Override
    public String role() {
        return "Developer";
    }

    @Override
    public String describe() {
        return super.describe() + " using " + language;
    }
}
