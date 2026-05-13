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

    private String name;
    private int age;
    private String email;
    private String career;

    public Student(String name, int age, String email, String career) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.career = career;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getCareer() {
        return career;
    }

    @Override
    public String toString() {
        return "Student{name='%s', age=%d, email='%s', career='%s'}"
                .formatted(name, age, email, career);
    }
}