/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentregistratiomanagementsystem;

/**
 *
 * @author saint
 */
import java.sql.*;
import java.sql.SQLException;
import javax.swing.*;
public class AssementDOA {
    public static boolean insertAssessmentType(String assessmentName) {

    String sql = "INSERT INTO AssessmentType(AssessmentName) VALUES(?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, assessmentName);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean insertAssessment(int assessmentTypeID,
                                       int moduleID,
                                       int academicYear,
                                       String semester,
                                       String title,
                                       int totalMarks) {

    String sql = "INSERT INTO Assessments "
            + "(AssessmentTypeID, ModuleID, AcademicYear, Semester, Title, TotalMarks) "
            + "VALUES(?,?,?,?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, assessmentTypeID);
        pst.setInt(2, moduleID);
        pst.setInt(3, academicYear);
        pst.setString(4, semester);
        pst.setString(5, title);
        pst.setInt(6, totalMarks);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean insertStudentMark(int assessmentID,
                                        String studentID,
                                        double markObtained) {

    String sql = "INSERT INTO StudentAssessmentMarks "
            + "(AssessmentID, StudentID, MarkObtained) "
            + "VALUES(?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, assessmentID);
        pst.setString(2, studentID);
        pst.setDouble(3, markObtained);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean updateStudentMark(int marksID,
                                        double markObtained) {

    String sql = "UPDATE StudentAssessmentMarks "
            + "SET MarkObtained=? "
            + "WHERE MarksID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setDouble(1, markObtained);
        pst.setInt(2, marksID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getAssessmentTypes() {

    String sql = "SELECT * FROM AssessmentType ORDER BY AssessmentName";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getAssessments(int moduleID,
                                       int academicYear,
                                       String semester) {

    String sql = "SELECT a.AssessmentID, "
            + "a.Title, "
            + "a.TotalMarks, "
            + "t.AssessmentName "
            + "FROM Assessments a "
            + "INNER JOIN AssessmentType t "
            + "ON a.AssessmentTypeID=t.AssessmentTypeID "
            + "WHERE a.ModuleID=? "
            + "AND a.AcademicYear=? "
            + "AND a.Semester=?";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, moduleID);
        pst.setInt(2, academicYear);
        pst.setString(3, semester);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getStudentMarks(String studentID,
                                        int moduleID) {

    String sql =
        "SELECT a.Title, " +
        "t.AssessmentName, " +
        "sm.MarkObtained, " +
        "a.TotalMarks " +
        "FROM StudentAssessmentMarks sm " +
        "INNER JOIN Assessments a " +
        "ON sm.AssessmentID=a.AssessmentID " +
        "INNER JOIN AssessmentType t " +
        "ON a.AssessmentTypeID=t.AssessmentTypeID " +
        "WHERE sm.StudentID=? " +
        "AND a.ModuleID=?";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, studentID);
        pst.setInt(2, moduleID);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static boolean deleteAssessment(int assessmentID) {

    String sql = "DELETE FROM Assessments WHERE AssessmentID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, assessmentID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean markExists(int assessmentID,
                                 String studentID) {

    String sql = "SELECT 1 FROM StudentAssessmentMarks "
               + "WHERE AssessmentID=? AND StudentID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, assessmentID);
        pst.setString(2, studentID);

        ResultSet rs = pst.executeQuery();

        return rs.next();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
}
