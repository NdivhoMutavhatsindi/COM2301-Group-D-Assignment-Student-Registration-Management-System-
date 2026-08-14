/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentregistratiomanagementsystem;

/**
 *
 * @author saint
 */
public class generateStudentID {
    public static String generateStudentNumber(String ID){
        
        String year = String.valueOf(java.time.Year.now().getValue());
        String id = ID.substring(6, 10);
        
        return year + id;
    }
}
