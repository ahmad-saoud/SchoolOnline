package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Course Class Tests")
public class CourseTest {
    private Course course ; 

    @BeforeEach
    public void setUp(){
        course  = new Course("COURSE1" , "CS50" , 50 );
    }

    @Test
    @DisplayName("Test Basic Setters and Getters")
    public void testCourse(){
        course.setName("CS20");
        assertEquals("CS20", course.getName());
        assertEquals(50, course.getCredits());
    }
}
