package com.dsa.stage02.relationships;

public class Course {
    private final String code;
    private final String title;

    public Course(String code, String title) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Code must not be blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        this.code = code;
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }
}
