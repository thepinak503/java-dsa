package com.dsa.stage02.inheritance;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return getName() + " barks";
    }

    public String fetch() {
        return getName() + " fetches the ball";
    }
}
