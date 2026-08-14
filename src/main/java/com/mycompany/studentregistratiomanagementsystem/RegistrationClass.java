/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentregistratiomanagementsystem;

/**
 *
 * @author saint
 */
import java.util.ArrayList;
public class RegistrationClass {
     // Personal Details
    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;
    private String maritalStatus;
    private String idType;
    private String employmentStatus;

    // Contact
    private String email;
    private String phone;

    // Address
    private String province;
    private String city;
    private String suburb;

    // Next of Kin
    private String nokName;
    private String nokEmail;
    private String nokPhone;

    // Course
    private int courseID;

    // Login
    private String password;

    private ArrayList<MatricResults> matricResults = new ArrayList<>();
}
