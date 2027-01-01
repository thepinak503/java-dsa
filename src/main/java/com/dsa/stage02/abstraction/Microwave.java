package com.dsa.stage02.abstraction;

public class Microwave extends Appliance {
    public Microwave(String brand) {
        super(brand);
    }

    @Override
    public String operate() {
        return "heating food";
    }

    public String heat(int seconds) {
        if (seconds <= 0) {
            throw new IllegalArgumentException("Seconds must be positive");
        }
        return getBrand() + " heats food for " + seconds + " seconds";
    }
}
