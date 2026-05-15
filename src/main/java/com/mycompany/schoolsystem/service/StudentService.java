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

        if(student.getName().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }

        if(student.getAge() < 0) {
            throw new IllegalArgumentException("Invalid age");
        }

        if(!student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        
        if(student.getCareer().isEmpty()) {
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
}
