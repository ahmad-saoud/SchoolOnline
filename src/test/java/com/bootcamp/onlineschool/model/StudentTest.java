package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {

    private Student student;
    private Course course;
    private Course course2;
    private Course course3;
    private Course course4;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", 22, "john@school.edu");
        course = new Course("COURSE1", "CS50", 50);
        course2 = new Course("COURSE2", "AI", 20);
        course3 = new Course("COURSE3", "SE", 80);
        course4 = new Course("COURSE4", "Any", 40);
    }

    @Test
    @DisplayName("Student age test")
    public void testStudentAge() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
        assertTrue(() -> student.setAge(16));
        assertTrue(() -> student.setAge(100));
        assertTrue(() -> student.setAge(50));
    }

    @Test
    @DisplayName("Student email test")
    public void testStudentEmail() {
        student = new Student("STU001", "Ahmad Saoud", 25, "ahmad...");
        assertFalse(student.isValidEmail());
        student = new Student("STU001", "Ahmad Saoud", 25, "ahmad@school.edu");
        assertTrue(student.isValidEmail());

    }

    @Test
    @DisplayName("test GPA calculations with all A s ")
    public void testAllGPAA() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(course, "A");
        grades.put(course2, "A");
        grades.put(course3, "A");
        assertEquals(4, student.calculateGPA(grades));
    }

    @Test
    @DisplayName("test GPA calculations ")
    public void testGPACalculation() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(course, "A");
        grades.put(course2, "B");
        grades.put(course3, "C");
        assertEquals(3, student.calculateGPA(grades));

        assertThrows(IllegalArgumentException.class, ()->student.calculateGPA(null));

        grades.put(course, "G");
        assertThrows(IllegalArgumentException.class, ()->student.calculateGPA(grades));

        
        assertEquals(0, student.calculateGPA(new HashMap<>()));


    }

    @Test
    @DisplayName("test course enrollment for a student")
    public void testEnrollment() {
        assertTrue(student.enrollInCourse(course));
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(null));
        assertThrows(IllegalArgumentException.class, () -> student.dropCourse(null));
        student.enrollInCourse(course);
        assertTrue(student.dropCourse("COURSE1"));
        student.enrollInCourse(course);
        assertFalse(student.enrollInCourse(course));
        assertEquals(50, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getID());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());

        Student invalidStudent = new Student("STU002", "Jane Doe", 22, "invalid-email");
        assertFalse(invalidStudent.isValidEmail());
    }

    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());

        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());

        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }

    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");

        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();

        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }

    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", 22, "different@school.edu");
        Student student3 = new Student("STU002", "John Doe", 22, "john@school.edu");

        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
}
