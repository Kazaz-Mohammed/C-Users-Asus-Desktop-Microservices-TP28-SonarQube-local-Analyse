package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * Tests unitaires pour la classe Student
 */
class StudentTest {
    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("John Doe", 20);
    }

    @Test
    void testGetName() {
        assertEquals("John Doe", student.getName());
    }

    @Test
    void testSetAge() {
        student.setAge(21);
        assertEquals(21, student.getAge());
    }

    @Test
    void testAddCourse() {
        student.addCourse("Math");
        student.addCourse("Physics");
        assertEquals(2, student.getCourses().size());
    }

    @Test
    void testCalculateAverage() {
        List<Double> grades = Arrays.asList(15.0, 18.0, 12.0, 20.0);
        student.calculateAverage(grades);
        assertEquals(16.25, student.getAverageGrade(), 0.01);
    }

    @Test
    void testGenerateReport() {
        student.addCourse("Math");
        student.addCourse("Physics");
        String report = student.generateReport();
        assertNotNull(report);
        assertTrue(report.contains("John Doe"));
    }
}

