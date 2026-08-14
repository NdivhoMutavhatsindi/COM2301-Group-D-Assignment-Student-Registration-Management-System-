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
public class AcademicRecordDOA {
    public static boolean insertAcademicRecord(String studentID,
                                           int moduleID,
                                           int academicYear,
                                           double finalMark,
                                           String status) {

    String sql = "INSERT INTO AcademicRecord(StudentID, ModuleID, AcademicYear, FinalMark, Status) "
               + "VALUES(?,?,?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setInt(2, moduleID);
        pst.setInt(3, academicYear);
        pst.setDouble(4, finalMark);
        pst.setString(5, status);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean updateFinalMark(int academicRecordID,
                                      double finalMark,
                                      String status) {

    String sql = "UPDATE AcademicRecord "
               + "SET FinalMark=?, Status=? "
               + "WHERE AcademicRecordID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setDouble(1, finalMark);
        pst.setString(2, status);
        pst.setInt(3, academicRecordID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getStudentAcademicRecord(String studentID) {

    String sql =
        "SELECT " +
        "m.ModuleCode, " +
        "m.ModuleName, " +
        "a.AcademicYear, " +
        "m.Semester, " +
        "a.FinalMark, " +
        "a.Status " +
        "FROM AcademicRecord a " +
        "INNER JOIN Modules m ON a.ModuleID = m.ModuleID " +
        "WHERE a.StudentID=? " +
        "ORDER BY a.AcademicYear, m.Semester";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, studentID);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getModuleRecord(String studentID,
                                        int moduleID) {

    String sql = "SELECT * FROM AcademicRecord "
               + "WHERE StudentID=? AND ModuleID=?";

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
    
    public static boolean recordExists(String studentID,
                                   int moduleID,
                                   int academicYear) {

    String sql = "SELECT 1 FROM AcademicRecord "
               + "WHERE StudentID=? "
               + "AND ModuleID=? "
               + "AND AcademicYear=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setInt(2, moduleID);
        pst.setInt(3, academicYear);

        ResultSet rs = pst.executeQuery();

        return rs.next();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean deleteAcademicRecord(int academicRecordID) {

    String sql = "DELETE FROM AcademicRecord "
               + "WHERE AcademicRecordID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, academicRecordID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getModuleResults(int moduleID,
                                         int academicYear) {

    String sql =
        "SELECT " +
        "s.StudentID, " +
        "s.FirstName, " +
        "s.LastName, " +
        "a.FinalMark, " +
        "a.Status " +
        "FROM AcademicRecord a " +
        "INNER JOIN Students s ON a.StudentID = s.StudentID " +
        "WHERE a.ModuleID=? " +
        "AND a.AcademicYear=? " +
        "ORDER BY s.LastName";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, moduleID);
        pst.setInt(2, academicYear);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
}
