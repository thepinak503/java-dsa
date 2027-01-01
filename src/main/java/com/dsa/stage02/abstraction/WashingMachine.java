package com.dsa.stage02.abstraction;

public class WashingMachine extends Appliance {
    public WashingMachine(String brand) {
        super(brand);
    }

    @Override
    public String operate() {
        return "washing clothes";
    }

    public String wash(int minutes) {
        if (minutes <= 0) {
            throw new IllegalArgumentException("Minutes must be positive");
        }
        return getBrand() + " washes for " + minutes + " minutes";
    }
}
