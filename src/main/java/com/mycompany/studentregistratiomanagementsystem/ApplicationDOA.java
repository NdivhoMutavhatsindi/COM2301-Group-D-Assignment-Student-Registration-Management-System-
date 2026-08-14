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
public class ApplicationDOA {
    public static int submitApplication(String studentID,
                                    int courseID,
                                    Date applicationDate,
                                    String status) {

    int applicationID = -1;

    String sql = "INSERT INTO Applications(StudentID, CourseID, ApplicationDate, Status) "
               + "VALUES(?,?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        pst.setString(1, studentID);
        pst.setInt(2, courseID);
        pst.setDate(3, applicationDate);
        pst.setString(4, status);

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();

        if(rs.next()) {
            applicationID = rs.getInt(1);
        }

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return applicationID;
}
    
    public static boolean insertMatricResult(int applicationID,
                                         int subjectID,
                                         int marks,
                                         int apsPoints,
                                         int year) {

    String sql = "INSERT INTO MatricResults(ApplicationID, SubjectID, Marks, APSPoints, Year) "
               + "VALUES(?,?,?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, applicationID);
        pst.setInt(2, subjectID);
        pst.setInt(3, marks);
        pst.setInt(4, apsPoints);
        pst.setInt(5, year);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getApplications(String studentID) {

    String sql = "SELECT a.ApplicationID, "
               + "c.CourseName, "
               + "a.ApplicationDate, "
               + "a.Status "
               + "FROM Applications a "
               + "INNER JOIN Courses c "
               + "ON a.CourseID = c.CourseID "
               + "WHERE a.StudentID=? "
               + "ORDER BY a.ApplicationDate DESC";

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
    
    public static boolean updateApplicationStatus(int applicationID,
                                              String status) {

    String sql = "UPDATE Applications SET Status=? WHERE ApplicationID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, status);
        pst.setInt(2, applicationID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getMatricResults(int applicationID) {

    String sql = "SELECT s.SubjectName, "
               + "m.Marks, "
               + "m.APSPoints, "
               + "m.Year "
               + "FROM MatricResults m "
               + "INNER JOIN Subjects s "
               + "ON m.SubjectID = s.SubjectID "
               + "WHERE m.ApplicationID=?";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, applicationID);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static boolean deleteApplication(int applicationID) {

    String sql = "DELETE FROM Applications WHERE ApplicationID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, applicationID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean hasApplied(String studentID) {

    String sql = "SELECT 1 FROM Applications WHERE StudentID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);

        ResultSet rs = pst.executeQuery();

        return rs.next();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    
}
