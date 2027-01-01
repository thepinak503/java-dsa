package com.dsa.stage02.inheritance;

public class ElectricCar extends Car {
    private final int batteryRangeKm;

    public ElectricCar(String brand, int batteryRangeKm) {
        super(brand);
        if (batteryRangeKm <= 0) {
            throw new IllegalArgumentException("Battery range must be positive");
        }
        this.batteryRangeKm = batteryRangeKm;
    }

    public int getBatteryRangeKm() {
        return batteryRangeKm;
    }

    @Override
    public String describe() {
        return super.describe() + " and " + batteryRangeKm + " km electric range";
    }

    public String charge() {
        return getBrand() + " is charging";
    }
}
