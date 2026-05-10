/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.schoolsystem.service;

import com.mycompany.schoolsystem.model.Student;

/**
 *
 * @author abrahamescamillapinelo
 */
public class StudentService {
    public void validateStudent(Student student) {
        String name = student.name;
            if(name.isEmpty()) {
                throw new IllegalArgumentException("Name is required");
            }
            
            String major = majorTextField.getText();
            if(major.isEmpty()) {
                throw new IllegalArgumentException("Major is required");
            }
            
            String email = emailTextField.getText();
            if(email.isEmpty()) {
                throw new IllegalArgumentException("Email is required");
            }
            
            String ageString = ageTextField.getText();
            if(ageString.isEmpty()) {
                throw new IllegalArgumentException("Age is required");
            }
            
            Integer age = Integer.parseInt(ageString);
    }
    
    public String generatePreview(Student student) {
        return "";
    }
}
