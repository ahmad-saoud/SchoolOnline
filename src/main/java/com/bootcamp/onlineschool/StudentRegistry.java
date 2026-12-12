package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Course;
import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;
    private List<Course> courses;

    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
        this.courses = new ArrayList<>();
    }

    /**
     * to add new course to the courses list
     * 
     * @param course
     */
    public void addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("You must enter a course");
        }
        courses.add(course);
    }

    /**
     * to remove course from the course list by its id
     * 
     * @param courseID
     * @return boolean
     */
    public boolean removeCourse(String courseID) {
        for (Course course : courses) {
            if (courseID.equals(course.getCourseID())) {
                courses.remove(course);
                return true;
            }
        }
        return false;
    }

    /**
     * to desplay all courses
     */
    public void displayAllCourses() {
        if (courses.isEmpty())
            System.out.println("There is no Courses to display");
        for (Course course : courses) {
            System.out.println(course.toString());
        }
    }

    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (!student.isValidAge()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getID(), student);
    }

    /**
     * to find student by GPA range given by min and max
     * 
     * @param min
     * @param max
     * @return
     */
    public List<Student> findStudentsByGPARange(double min, double max) {
        if (min< 0 || max <0 || min > 4.0 || max > 4.0 )
            throw new IllegalArgumentException();

        return students.stream().filter(s -> s.getGpa() >= min).filter(s -> s.getGpa() <= max)
                .collect(Collectors.toList());
    }

    /**
     * find students using their emails' domain 
     * @param domain
     * @return
     */
    public List<Student> findStudentsByEmailDomain(String domain) {
        if(domain == null )
            throw new IllegalArgumentException() ; 
        return students.stream().filter(s -> s.getEmail().split("@")[1].equalsIgnoreCase(domain)).collect(Collectors.toList());
    }

    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }

    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }

    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }

    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }
    /**
     * find students using their email address 
     * @param email
     * @return
     */
    public Student findStudentByEmail(String email){
        if(email == null )
            throw new IllegalArgumentException();
        Student res = null ;
        for (Student student : students) {
           if(student.getEmail().equalsIgnoreCase(email)){
               res = student ; 
               break ; 
           }
            
        }

        return res; 
    }
    
    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }
}
