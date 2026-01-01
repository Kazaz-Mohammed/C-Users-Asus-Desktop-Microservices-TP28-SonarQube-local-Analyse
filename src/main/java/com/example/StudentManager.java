package com.example;

import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire d'étudiants
 */
public class StudentManager {
    private Map<String, Student> students;

    public StudentManager() {
        this.students = new HashMap<>();
    }

    public void addStudent(Student student) {
        // Bug potentiel : pas de vérification null
        students.put(student.getName(), student);
    }

    public Student getStudent(String name) {
        // Bug : peut retourner null
        return students.get(name);
    }

    // Code smell : méthode trop complexe
    public void processStudents() {
        for (Map.Entry<String, Student> entry : students.entrySet()) {
            Student student = entry.getValue();
            if (student != null) {
                if (student.getAge() > 18) {
                    if (student.getCourses().size() > 0) {
                        System.out.println("Processing: " + student.getName());
                    }
                }
            }
        }
    }

    // Code smell : code dupliqué avec Student.printInfo()
    public void displayStudentInfo(Student student) {
        if (student != null) {
            System.out.println("Name: " + student.getName());
            System.out.println("Age: " + student.getAge());
        }
    }
}

