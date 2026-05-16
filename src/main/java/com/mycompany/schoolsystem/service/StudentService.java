/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.schoolsystem.service;

import com.mycompany.schoolsystem.model.Student;
import java.util.ArrayList;

/**
 *
 * @author abrahamescamillapinelo
 */
public class StudentService {

    private ArrayList<Student> students;

    public StudentService() {
        students = new ArrayList<>();
    }

    public void validateStudent(Student student) {

        if (student.getName().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }

        if (student.getAge() < 0) {
            throw new IllegalArgumentException("Invalid age");
        }

        if (!student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        if (student.getCareer().isEmpty()) {
            throw new IllegalArgumentException("Career is required");
        }
    }

    public String generatePreview(Student student) {

        return """
               Student Preview
               --------------------------
               Name: %s
               Age: %d
               Email: %s
               Career: %s
               """
                .formatted(
                        student.getName(),
                        student.getAge(),
                        student.getEmail(),
                        student.getCareer()
                );
    }

    public void addStudent(Student student) {
        validateStudent(student);
        students.add(student);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public boolean removeStudent(String name) {
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (currentStudent.getName().equalsIgnoreCase(name)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public String generateStudentList() {
        if(students.isEmpty()) {
            return "No Students Registered";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("""
                       REGISTERED STUDENTS
                       ------------------------
                       """);

        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);

            builder.append(i + 1)
                    .append(". ")
                    .append(currentStudent.getName())
                    .append(" --  ")
                    .append(currentStudent.getEmail())
                    .append("\n");
        }
        
        return builder.toString();
    }
}
