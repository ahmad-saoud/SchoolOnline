package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Student Class Tests")
public class StudentTest {
    private Student student ; 

    @BeforeEach
    public void setup(){
        student = new Student("STU!", "Ahmad saoud", "ahmad@school.edu");
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0 , 2.0 , 3.5 , 4.0 })
    public void testValidGPAValues(double gpa ){
        assertDoesNotThrow(()->student.setGpa(gpa));
    }



}
