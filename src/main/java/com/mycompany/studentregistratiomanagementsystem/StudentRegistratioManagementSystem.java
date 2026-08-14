/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentregistratiomanagementsystem;

/**
 *
 * @author saint
 */
public class StudentRegistratioManagementSystem {

    public static void main(String[] args) {
        
        DBConnection.getConnection();
        SRM_Panels_JFrame frame = new SRM_Panels_JFrame();
        
        frame.setVisible(true);
    }
}
