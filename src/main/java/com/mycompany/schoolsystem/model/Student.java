/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.schoolsystem.model;

/**
 *
 * @author abrahamescamillapinelo
 */
public class Student {
    public String name;
    public Integer age;
    public String email;
    public String career;
    
    public Student(String name, Integer age, String email, String career) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.career = career;
    }
    
    @Override
    public String toString() {
        return "Student{name='%s', age='%d', email='%s', career='%s'}".formatted(name, age, email, career);
    }
}
