package com.dsa.stage02.relationships;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private final String name;
    private final List<Course> courses = new ArrayList<>();

    public Student(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void enroll(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null");
        }
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public boolean isEnrolled(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null");
        }
        return courses.contains(course);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}
