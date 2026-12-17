package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Test Teacher Class")
public class TeacherTest {

    @Nested
    @DisplayName("Test Teacher Creation")
    public class ConstructorTests {
        private Teacher teacher;

        @BeforeEach
        public void setup() {
            teacher = new Teacher("TEACH1", "Ahmad Saoud", "ahmadteach@school.edu", "SE", 9);
        }

        @Test
        @DisplayName("test valid teacher creation")
        public void testTeacherCreation() {
            assertDoesNotThrow(() -> new Teacher("TEACH1", "Ahmad Saoud", "ahmad@teach.com", "SE", 10));
        }

        @Test
        @DisplayName("test invalid teacher creation")
        public void testInvTeacherCreation() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("TEACH1", "ahmad", "ahmad@tech.com", "SE", -2));
            assertThrows(IllegalArgumentException.class, () -> new Teacher("TEACH1", "ahmad", "ahmad.com", "SE", 10));
            assertThrows(IllegalArgumentException.class, () -> new Teacher("TEACH1", "ahmad", "a.com", "SE", -2));
        }
    }

    @Nested
    public class CourseManagemetTests {
        Teacher teacher;
        Course course;

        @BeforeEach
        public void setup() {
            teacher = new Teacher("TEACH1", "Ahmad Saoud", "ahmadteach@school.edu", "SE", 9);
            course = new Course("COURSE1", "Advanced SE", 40, "ahmad saoud", 10);
        }

        @Test
        @DisplayName("should add course successfully")
        public void testSuccessAddingCourse() {
            assertDoesNotThrow(() -> teacher.addCourse(course));
        }

        @Test
        @DisplayName("should fail to add course with exception")
        public void testFaildtoAddNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.addCourse(null));
        }

        @Test
        @DisplayName("should remove course successfully")
        public void testSuccessToRemoveCourse() {
            teacher.addCourse(course);
            assertTrue(teacher.removeCourse(course));
        }

        @Test
        @DisplayName("should thro an error because course is null")
        public void testFailedToRemoveCourse() {
            teacher.addCourse(course);
            assertTrue(teacher.removeCourse(course));
        }

        @Test
        @DisplayName("should return false because course is not added before")
        public void testFaildToRemoveUnaddedCourse() {
            assertFalse(teacher.removeCourse(course));
        }

    }

    @Nested
    public class ExperienceTests {
        Teacher teacher;

        @BeforeEach
        public void setup(){
            teacher = new Teacher("TEACH1", "ahmad", "Ahmad@school.edu", "SE", 4);
        }

        @Test
        @DisplayName("should return experiences (true) ")
        public void testExperiencedTeacher() {
             teacher = new Teacher("TEACH1", "ahmad", "Ahmad@school.edu", "SE", 6);
            assertTrue(() -> teacher.isExperienced());
        }

        @Test
        @DisplayName("should return not experiences (false) ")
        public void testUnExperiencedTeacher() {
            teacher.setExperienceYears(2);
            assertFalse(() -> teacher.isExperienced());
        }
        
        @Test
        @DisplayName("should throw an error")
        public void testSetNegativeExperience(){
            assertThrows(IllegalArgumentException.class, ()->teacher.setExperienceYears(-23));
        }

    }

    @Nested
    public class ValidationTests{
        Teacher teacher ; 

        @BeforeEach
        public void setup(){
            teacher = new Teacher("TEACH1", "ahmad", "Ahmad@school.edu", "SE", 4);
        }

        @Test
        @DisplayName("should return true")
        public void testValidEmail(){
            assertTrue(teacher.isValidEmail());
        }

        @Test
        @DisplayName("should return false ")
        public void setInvalidEmail(){
            teacher = new Teacher("TEACH1", "ahmad", "Ahmad@dd.edu", "SE", 4);
            assertFalse(teacher.isValidEmail());
        }
    }
}
