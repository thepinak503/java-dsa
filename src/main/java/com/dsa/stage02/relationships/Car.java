package com.dsa.stage02.relationships;

public class Car {
    private final String model;
    private final Engine engine;

    public Car(String model, int horsepower) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model must not be blank");
        }
        this.model = model;
        this.engine = new Engine(horsepower);
    }

    public String getModel() {
        return model;
    }

    public Engine getEngine() {
        return engine;
    }

    public void start() {
        engine.start();
    }

    public void stop() {
        engine.stop();
    }

    public boolean isRunning() {
        return engine.isRunning();
    }
}
