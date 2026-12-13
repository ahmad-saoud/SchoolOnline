package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Testing User Functionality")
public class UserTest {
    private User user ;
    private User student ; 
    private User teacher ;

    @BeforeEach
    public void setUp(){
        this.student = new Student("STU1" , "ahmad"  , 20 , "ahmadnasaoud@school.edu") ;
        this.teacher = new Teacher("TEACH1" , "Ahmad Saoud", "ahmad@school.edu" , "CS") ;
    }

    @Test
    @DisplayName("test user polymorphism")
    public void testUserPolymorphism(){
        assertEquals("Teacher: Ahmad Saoud\n" + //
                        "Email: ahmad@school.edu\n" + //
                        "Department: CS\n", teacher.toString());
        assertEquals("Student{id='STU1', name='ahmad',age=20, email='ahmadnasaoud@school.edu', gpa=0.00}", student.toString());
    }
}
