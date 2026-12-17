package com.bootcamp.onlineschool;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.stream;

import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import com.bootcamp.onlineschool.model.Student;

@DisplayName("test student register with parameterized tests")
public class StudentRegistryParameterizedTest {
    Student student ; 
    StudentRegistry registry ; 

    @BeforeEach
    public void setup(){
        registry = new StudentRegistry() ;
    }

    static public Stream<Student> method(){
         return IntStream.range(0, 15)
                .mapToObj(i ->  new Student("STU"+i , "name", "email@school.edu"))
                .limit(15);
    }

    @ParameterizedTest
    @DisplayName("test valid emails for students registery")
    @ValueSource(strings = {"ahmad@school.edu", "samir@school.edu" , "salam@school.edu", "samer@school.edu" , "salma@school.edu" , "fahd@school.edu", "huda@school.edu" , "samar@school.edu", "saosan@school.edu", "samira@school.edu"})
    public void testValidStudentEmails(String email ){
        student = new Student("STU1", "name", email);
        assertTrue(student.isValidEmail());
    }

    @ParameterizedTest
    @DisplayName("test GPA boundries")
    @CsvSource({
        "STU1, ahmad, ahmad@school.edu, 0.0",
        "STU1, ahmad, ahmad@school.edu, 1.5",
        "STU1, ahmad, ahmad@school.edu, 2.5",
        "STU1, ahmad, ahmad@school.edu, 2.0",
        "STU1, ahmad, ahmad@school.edu, 3.0",
        "STU1, ahmad, ahmad@school.edu, 3.5",
        "STU1, ahmad, ahmad@school.edu, 4.0",
    })
    public void testGPABoundries(String id , String name , String email , double GPA){
        
        assertDoesNotThrow(()->new Student(id, name, email, GPA)); 
    }
    
    @ParameterizedTest
    @DisplayName("test bulk student creation")
    @MethodSource("method")
    public void testBulkStudenCreation(Student student ){
        assertDoesNotThrow(()->registry.addStudent(student));
        assertEquals(student, registry.findStudentById(student.getStudentId()));
    }
}
