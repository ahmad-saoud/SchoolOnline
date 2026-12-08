package com.bootcamp.onlineschool.model;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student{
    private String studentId;
    private String name;
    private int age ; 
    private String email;
    private double gpa;
    private List<Course> enrolledCourses ; 
    
    // Constructor with required fields
    public Student(String studentId, String name,int age, String email) {
        this.studentId = studentId;
        this.name = name;
        this.age = age ; 
        this.email = email;
        this.gpa = 0.0;
    }

    // Constructor with all fields
    public Student(String studentId, String name,int age, String email, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.age = age ; 
        this.email = email;
        this.gpa = gpa;
    }


    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    public void setAge(int age){
        if(age>=16 && age <= 100 )
            this.age = age  ;
        throw new IllegalArgumentException("age must be between 16 and 100 ");
    }
    
    // Validate email format
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".") && email.endsWith("@school.edu");
    }
    
    public boolean isValidID(){
        return studentId != null && studentId.startsWith("STU");
    }

    public boolean isValidAge(){
        return age >= 16 && age <= 100 ; 
    }

    public void enrollInCourse(Course course){
        this.enrolledCourses.add(course);
    }
    public void dropCourse(String courseID){
        Course target = null ; 
        for (Course course : enrolledCourses) {
            if(course.getCourseID().equals(courseID)){
                target = course ; 
                break ;
            }
        }
        enrolledCourses.remove(target);
    }
    public List<Course> getEnrolledCourses(){
        return List.copyOf(enrolledCourses);
    }
    public int getTotalCredits(){
        int totalCredits = 0 ; 
        for (Course course : enrolledCourses) {
            totalCredits += course.getCredits() ; 
        }
        return  totalCredits ; 
    }

    public double calculateGPA(Map<Course, String> grades){
        double result  = 0.0  ; 
        int c =  1 ; 
        for (Map.Entry<Course,String> entry : grades.entrySet()) {
            result += switch(entry.getValue()){
                case "A" -> 4.0 ; 
                case "B" -> 3.0 ; 
                case "C" -> 2.0 ; 
                case "D" -> 1.0 ;
                case "F" -> 0.0 ; 
                default -> throw new IllegalArgumentException("invalidd grade" ); 
            };
            c++ ; 
        }
        this.gpa = result/c ; 
        return result/c ; 
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s',age=%d, email='%s', gpa=%.2f}", 
                studentId, name, age, email, gpa);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
