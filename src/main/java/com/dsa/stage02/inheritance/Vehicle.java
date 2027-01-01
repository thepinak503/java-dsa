package com.dsa.stage02.inheritance;

public class Vehicle {
    private final String brand;

    public Vehicle(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand must not be blank");
        }
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public String describe() {
        return "Vehicle " + brand;
    }
}
