package com.dsa.stage02.inheritance;

public class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }

    @Override
    public String describe() {
        return "Car " + getBrand() + " with 4 wheels";
    }
}
