package com.dsa.stage01.io;

import java.util.Scanner;

public class InputOutputDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.hasNextLine() ? scanner.nextLine() : "";
        System.out.print("Enter your age: ");
        int age = scanner.hasNextInt() ? scanner.nextInt() : 0;
        System.out.print("Enter your favorite number: ");
        double favoriteNumber = scanner.hasNextDouble() ? scanner.nextDouble() : 0.0;
        System.out.printf("Hello, %s!%n", name);
        System.out.printf("You are %d years old.%n", age);
        System.out.printf("Next year you will be %d.%n", age + 1);
        System.out.printf("Your favorite number doubled is %.2f.%n", favoriteNumber * 2);
        scanner.close();
    }
}
