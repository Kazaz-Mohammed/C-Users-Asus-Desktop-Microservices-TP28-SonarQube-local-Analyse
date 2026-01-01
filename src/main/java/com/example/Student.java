package com.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un étudiant
 */
public class Student {
    private String name;
    private int age;
    private List<String> courses;
    private double averageGrade;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.courses = new ArrayList<>();
        this.averageGrade = 0.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        // Bug potentiel : pas de validation
        this.age = age;
    }

    public List<String> getCourses() {
        // Code smell : retourne la référence directe
        return courses;
    }

    public void addCourse(String course) {
        if (course != null) {
            courses.add(course);
        }
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public void calculateAverage(List<Double> grades) {
        // Bug potentiel : division par zéro non gérée
        double sum = 0;
        for (Double grade : grades) {
            sum += grade;
        }
        this.averageGrade = sum / grades.size();
    }

    // Code smell : méthode trop longue et complexe
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        report.append("Student Report\n");
        report.append("==============\n");
        report.append("Name: ").append(name).append("\n");
        report.append("Age: ").append(age).append("\n");
        report.append("Courses: ");
        for (int i = 0; i < courses.size(); i++) {
            report.append(courses.get(i));
            if (i < courses.size() - 1) {
                report.append(", ");
            }
        }
        report.append("\n");
        report.append("Average Grade: ").append(averageGrade).append("\n");
        return report.toString();
    }

    // Code smell : méthode non utilisée (dead code)
    public void unusedMethod() {
        System.out.println("This method is never called");
    }

    // Vulnérabilité potentielle : comparaison de strings
    public boolean checkName(String input) {
        // Code smell : utiliser equals() au lieu de ==
        return name == input;
    }

    // Bug : possible NullPointerException
    public int getCourseCount() {
        return courses.size();
    }

    // Code smell : duplication de code
    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Courses: " + courses.size());
    }
}

