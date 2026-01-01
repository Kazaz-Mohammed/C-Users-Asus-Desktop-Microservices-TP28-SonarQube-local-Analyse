package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour StudentManager
 */
class StudentManagerTest {
    private StudentManager manager;

    @BeforeEach
    void setUp() {
        manager = new StudentManager();
    }

    @Test
    void testAddStudent() {
        Student student = new Student("Alice", 22);
        manager.addStudent(student);
        assertNotNull(manager.getStudent("Alice"));
    }

    @Test
    void testGetStudent() {
        Student student = new Student("Bob", 21);
        manager.addStudent(student);
        Student retrieved = manager.getStudent("Bob");
        assertEquals("Bob", retrieved.getName());
    }
}

