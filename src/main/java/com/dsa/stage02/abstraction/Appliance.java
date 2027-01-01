package com.dsa.stage02.abstraction;

public abstract class Appliance {
    private final String brand;

    protected Appliance(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand must not be blank");
        }
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public abstract String operate();

    public String start() {
        return brand + ": " + operate();
    }
}
