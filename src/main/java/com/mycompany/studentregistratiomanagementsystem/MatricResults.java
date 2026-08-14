/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentregistratiomanagementsystem;

/**
 *
 * @author saint
 */
public class MatricResults {
     private int subjectID;
    private int marks;
    private int apsPoints;

    public MatricResults(int subjectID, int marks, int apsPoints) {
        this.subjectID = subjectID;
        this.marks = marks;
        this.apsPoints = apsPoints;
    }

    public int getSubjectID() {
        return subjectID;
    }

    public int getMarks() {
        return marks;
    }

    public int getApsPoints() {
        return apsPoints;
    }
}
