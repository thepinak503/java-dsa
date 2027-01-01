package com.dsa.stage02.inheritance;

public class Animal {
    private final String name;

    public Animal(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String speak() {
        return name + " makes a sound";
    }

    public String eat() {
        return name + " is eating";
    }
}
