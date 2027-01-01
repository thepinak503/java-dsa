package com.dsa.stage02.relationships;

public class Engine {
    private final int horsepower;
    private boolean running;

    public Engine(int horsepower) {
        if (horsepower <= 0) {
            throw new IllegalArgumentException("Horsepower must be positive");
        }
        this.horsepower = horsepower;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public boolean isRunning() {
        return running;
    }

    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
    }
}
