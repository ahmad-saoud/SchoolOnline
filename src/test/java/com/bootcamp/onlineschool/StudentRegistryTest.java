package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {

    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;

    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson", 22, "alice@school.edu", 3.8);
        student2 = new Student("STU002", "Bob Smith", 22, "bob@school.edu", 3.5);
        student3 = new Student("STU003", "Charlie Brown", 22, "charlie@school.edu", 3.9);
    }

    @Test
    @DisplayName("test getting top N students")
    public void testGetTopNStudent(){
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        assertThrows(IllegalArgumentException.class, ()->registry.getTopStudents(-1));
        assertThrows(IllegalArgumentException.class, ()->registry.getTopStudents(10));
        assertEquals(registry.getAllStudentsSortedByGpa(), registry.getTopStudents(3));
    }

    @Test
    @DisplayName("test percentile calculations")
    public void testPercentileStudents(){
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        assertEquals(Arrays.asList(student1, student2, student3), registry.getStudentsByFPAPercentile(0));
        assertEquals(Arrays.asList(student1, student2, student3), registry.getStudentsByFPAPercentile(50));
        assertEquals(Arrays.asList(), registry.getStudentsByFPAPercentile(100));
    }

    @Test
    @DisplayName("test finding students by email")
    public void testFindStudentsByEmail() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        assertEquals(student1, registry.findStudentByEmail("alice@school.edu"));
        assertEquals(student1, registry.findStudentByEmail("ALICE@school.edu"));
        assertNull(registry.findStudentByEmail("nothing@school.edu"));
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentByEmail(null));
    }

    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());

        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }

    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }

    @Test
    @DisplayName("test finding students by GPA range")
    public void testFindUsingGPARange() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> res = Arrays.asList(student1, student2, student3);
        assertEquals(res, registry.findStudentsByGPARange(0.0, 4.0));

        assertEquals(new ArrayList<>(), registry.findStudentsByGPARange(0.0, 2.0));
    }

    @Test
    @DisplayName("test filtering students using their email domain ")
    public void testFilteringByDomain(){
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> res = Arrays.asList(student1, student2, student3);
        assertEquals(res, registry.findStudentsByEmailDomain("SCHOOL.edu"));
    }

    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", 22, "invalid-email");
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }

    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);

        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());

        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }

    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());

        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }

    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());

        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());

        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }

    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }

    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }

    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());

        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }

    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }

    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }

    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());

        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }
}
