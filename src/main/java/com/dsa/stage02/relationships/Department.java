package com.dsa.stage02.relationships;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private final String name;
    private final List<Teacher> teachers = new ArrayList<>();

    public Department(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("Teacher must not be null");
        }
        if (!teachers.contains(teacher)) {
            teachers.add(teacher);
        }
    }

    public boolean removeTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("Teacher must not be null");
        }
        return teachers.remove(teacher);
    }

    public List<Teacher> getTeachers() {
        return Collections.unmodifiableList(teachers);
    }

    public int teacherCount() {
        return teachers.size();
    }
}
