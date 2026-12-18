package com.bootcamp.onlineschool;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.bootcamp.onlineschool.model.Course;
import com.bootcamp.onlineschool.model.Student;

@DisplayName("Test Advanced course enrollment")
public class CourseEnrollmentAdvancedTest {
    private Course course;

    @BeforeEach
    public void setup() {
        course = new Course("COURSE1", "CS50", 49, "ahmad", 30);
    }

    @Nested
    @DisplayName("tests for course capacity")
    public class CapacityTests {
        @Test
        @DisplayName("should return false")
        public void testIsNotFull() {
            assertFalse(course.isFull());
        }

        @ParameterizedTest
        @MethodSource("studentsFactory")
        @DisplayName("should register 30 students")
        public void testEnrollUpToCapacity(Student s) {
            course.addToWaitList(s);
            assertFalse(course.isFull());
        }

        @ParameterizedTest
        @MethodSource("studentsFactoryBeyondCapacity")
        @DisplayName("should give that the course if full of students")
        public void testEnrollBeyondCapacity(Student s) {
            //???
        }

        public static Stream<Student> studentsFactory() {
            return IntStream.range(0, 29)
                    .mapToObj(i -> new Student("STU" + i, "ahmad", "ahmad@school.edu")).limit(29);
        }

        public static Stream<Student> studentsFactoryBeyondCapacity() {
            return IntStream.range(0, 29)
                    .mapToObj(i -> new Student("STU" + i, "ahmad", "ahmad@school.edu")).limit(29);
        }
    }

    @Nested
    public class WaitListTests{

        @Test
        @DisplayName("add to waitlist when it is full")
        public void testAddToWaitlistWhenFull(){
            for (int i = 0 ; i < 30 ; i ++ ){
                course.addToWaitList(new Student("STU" + i , "name" , "email@school.edu"));
            }
            assertThrows(IllegalArgumentException.class, ()->course.addToWaitList(new Student("STU30", "name", "email@school.edu")));
        }

        
    }
}
