package com.dsa.stage02.comparison;

import java.util.Comparator;

public class StudentComparators {
    public static Comparator<Student> byName() {
        return Comparator.comparing((Student student) -> student.getName(), String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(Student::getId);
    }

    public static Comparator<Student> byGradeDescending() {
        return Comparator.comparingInt(Student::getGrade).reversed()
                .thenComparingInt(Student::getId);
    }

    public static Comparator<Student> byNameThenGradeDescending() {
        return Comparator.comparing((Student student) -> student.getName(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Comparator.comparingInt(Student::getGrade).reversed())
                .thenComparingInt(Student::getId);
    }
}
