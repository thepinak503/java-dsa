package com.dsa.stage02.comparison;

public class Student implements Comparable<Student> {
    private final int id;
    private final String name;
    private final int grade;

    public Student(int id, String name, int grade) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be positive");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public int compareTo(Student other) {
        if (other == null) {
            throw new IllegalArgumentException("Other student must not be null");
        }
        return Integer.compare(id, other.id);
    }

    @Override
    public String toString() {
        return id + ":" + name + ":" + grade;
    }
}
