package com.dsa.stage00.hello;

public class HelloWorld {

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "World";
        System.out.println(greet(name));
    }

    public static String greet(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name must not be null");
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            return "Hello, World!";
        }
        return "Hello, " + trimmed + "!";
    }
}
