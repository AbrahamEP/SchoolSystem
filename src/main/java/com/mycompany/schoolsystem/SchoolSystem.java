/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.schoolsystem;

import com.mycompany.schoolsystem.ui.AddStudentFormFrame;
import javax.swing.JFrame;

/**
 *
 * @author abrahamescamillapinelo
 */
public class SchoolSystem {

    public static void main(String[] args) {
        JFrame studentRegisterFrame = new AddStudentFormFrame();
        studentRegisterFrame.setSize(500, 500);
        studentRegisterFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        studentRegisterFrame.setVisible(true);
    }
}
