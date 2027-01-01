package com.dsa.stage02.relationships;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RelationshipsTest {
    @Test
    void carOwnsItsEngineThroughComposition() {
        Car car = new Car("Civic", 150);
        assertEquals("Civic", car.getModel());
        assertNotNull(car.getEngine());
        assertEquals(150, car.getEngine().getHorsepower());
        assertFalse(car.isRunning());
        car.start();
        assertTrue(car.isRunning());
        assertTrue(car.getEngine().isRunning());
        car.stop();
        assertFalse(car.isRunning());
        assertFalse(car.getEngine().isRunning());
    }

    @Test
    void engineCanBeUsedStandalone() {
        Engine engine = new Engine(200);
        assertEquals(200, engine.getHorsepower());
        assertFalse(engine.isRunning());
        engine.start();
        assertTrue(engine.isRunning());
        engine.stop();
        assertFalse(engine.isRunning());
    }

    @Test
    void departmentAggregatesExternalTeachers() {
        Teacher math = new Teacher("Ada", "Math");
        Teacher physics = new Teacher("Bo", "Physics");
        Department department = new Department("Science");
        assertEquals("Science", department.getName());
        assertEquals(0, department.teacherCount());
        department.addTeacher(math);
        department.addTeacher(physics);
        department.addTeacher(math);
        assertEquals(2, department.teacherCount());
        assertEquals("Ada", math.getName());
        assertEquals("Math", math.getSubject());
        assertTrue(department.removeTeacher(math));
        assertFalse(department.removeTeacher(math));
        assertEquals(1, department.teacherCount());
        assertEquals(List.of(physics), department.getTeachers());
    }

    @Test
    void departmentListCannotBeModifiedFromOutside() {
        Department department = new Department("Arts");
        department.addTeacher(new Teacher("Cy", "Music"));
        List<Teacher> view = department.getTeachers();
        assertThrows(UnsupportedOperationException.class, () -> view.add(new Teacher("Di", "Art")));
        assertEquals(1, department.teacherCount());
    }

    @Test
    void studentAssociatesWithCourses() {
        Course java = new Course("CS101", "Java Basics");
        Course algorithms = new Course("CS201", "Algorithms");
        Student student = new Student("Eve");
        assertEquals("Eve", student.getName());
        assertFalse(student.isEnrolled(java));
        student.enroll(java);
        student.enroll(java);
        assertTrue(student.isEnrolled(java));
        assertEquals(List.of(java), student.getCourses());
        student.enroll(algorithms);
        assertEquals(2, student.getCourses().size());
        assertEquals("CS201", algorithms.getCode());
        assertEquals("Algorithms", algorithms.getTitle());
        assertThrows(UnsupportedOperationException.class, () -> student.getCourses().add(new Course("CS301", "Extra")));
    }

    @Test
    void invalidRelationshipArgumentsAreRejected() {
        Department department = new Department("Science");
        Student student = new Student("Eve");
        assertThrows(IllegalArgumentException.class, () -> new Car(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new Car("  ", 100));
        assertThrows(IllegalArgumentException.class, () -> new Car("Civic", 0));
        assertThrows(IllegalArgumentException.class, () -> new Engine(-1));
        assertThrows(IllegalArgumentException.class, () -> new Teacher(null, "Math"));
        assertThrows(IllegalArgumentException.class, () -> new Teacher("Ada", " "));
        assertThrows(IllegalArgumentException.class, () -> new Department(""));
        assertThrows(IllegalArgumentException.class, () -> department.addTeacher(null));
        assertThrows(IllegalArgumentException.class, () -> department.removeTeacher(null));
        assertThrows(IllegalArgumentException.class, () -> new Student(null));
        assertThrows(IllegalArgumentException.class, () -> new Course("", "Title"));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS1", null));
        assertThrows(IllegalArgumentException.class, () -> student.enroll(null));
        assertThrows(IllegalArgumentException.class, () -> student.isEnrolled(null));
    }
}
