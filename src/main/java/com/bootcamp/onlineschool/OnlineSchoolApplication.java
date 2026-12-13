package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.model.Teacher;
import com.bootcamp.onlineschool.model.User;

/**
 * Lab 1: Java Fundamentals
 * 
 * This is a simple Java application demonstrating core Java concepts:
 * - Classes and Objects
 * - Encapsulation
 * - Collections
 * - String manipulation
 * - Basic algorithms
 */
public class OnlineSchoolApplication {
    
    public static void main(String[] args) {

        User teacher  = new Teacher("TEACH1", "Ahmad Saoud", "ahmad@school.edu", "CS");
        System.out.println(teacher.toString());

        // Course c = new Course("COURSE1" , "CS50" , 2);
        // Course c2 = new Course("COURSE2" , "ASE" , 3);
        // Course c3 = new Course("COURSE3", "java in depth", 4);
        // StudentRegistry registry = new StudentRegistry() ;
        // registry.addCourse(c);
        // registry.addCourse(c2);
        // registry.addCourse(c3);
        // System.out.println("all courses before removing ");
        // registry.displayAllCourses();
        // registry.removeCourse("COURSE2") ;
        // System.out.println("courses after removing the second one ");
        // registry.displayAllCourses();

        // Student student = new Student("STU1", "ahmad", 20, "ahmadnasaoud@school.edu" , 23 );
        // Student student1 = new Student("STU001", "Alice Johnson", 23 , "alice@school.edu" , 50.0);
        // Student student2 = new Student("STU002", "Bob Smith", 23 , "bob@school.edu" , 34.0);
        // Student student3 = new Student("STU003", "Charlie Brown", 23 , "charlie@school.edu", 22.0);
        // StudentRegistry r = new StudentRegistry();
        // r.addStudent(student1);
        // r.addStudent(student3);
        // r.addStudent(student2);
        // r.addStudent(student);
        // System.out.println(r.findStudentsByGPARange(30, 90));
        // System.out.println(r.findStudentsByEmailDomain("school.edu"));
        // System.out.println("=== Online School - Lab 1: Java Fundamentals ===\n");
        
        // // Example: Create and display students
        // StudentRegistry registry = new StudentRegistry();
        
        // // Add some students
        
        // registry.addStudent(student1);
        // registry.addStudent(student2);
        // registry.addStudent(student3);
        
        // // Display all students
        // System.out.println("All Students:");
        // registry.displayAllStudents();
        
        // // Search for a student
        // System.out.println("\nSearching for student with ID 'STU002':");
        // Student found = registry.findStudentById("STU002");
        // if (found != null) {
        //     System.out.println("Found: " + found);
        // }
        
        // // Count students
        // System.out.println("\nTotal students: " + registry.getStudentCount());
    }
}
