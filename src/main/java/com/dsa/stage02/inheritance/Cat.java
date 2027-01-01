package com.dsa.stage02.inheritance;

public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return getName() + " meows";
    }

    public String scratch() {
        return getName() + " scratches the post";
    }
}
