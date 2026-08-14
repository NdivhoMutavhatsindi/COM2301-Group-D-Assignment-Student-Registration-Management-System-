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
public class CourseDOA {
    public static boolean insertFaculty(String facultyName) {

    String sql = "INSERT INTO Faculty(FacultyName) VALUES(?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, facultyName);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean insertCourse(
        int facultyID,
        String courseCode,
        String courseName,
        String duration,
        String description) {

    String sql = "INSERT INTO Courses(FacultyID, CourseCode, CourseName, Duration, Description) "
               + "VALUES(?,?,?,?,?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, facultyID);
        pst.setString(2, courseCode);
        pst.setString(3, courseName);
        pst.setString(4, duration);
        pst.setString(5, description);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean assignModule(
        int courseID,
        int moduleID) {

    String sql = "INSERT INTO CourseModule(CourseID, ModuleID) VALUES(?,?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, courseID);
        pst.setInt(2, moduleID);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getAllFaculties() {

    String sql = "SELECT * FROM Faculty ORDER BY FacultyName";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        return pst.executeQuery();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getCoursesByFaculty(int facultyID) {

    String sql = "SELECT * FROM Courses WHERE FacultyID=? ORDER BY CourseName";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, facultyID);

        return pst.executeQuery();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getAllCourses() {

    String sql = "SELECT * FROM Courses ORDER BY CourseName";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        return pst.executeQuery();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static boolean deleteCourse(int courseID) {

    String sql = "DELETE FROM Courses WHERE CourseID=?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, courseID);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean updateCourse(
        int courseID,
        int facultyID,
        String courseCode,
        String courseName,
        String duration,
        String description) {

    String sql = "UPDATE Courses SET "
            + "FacultyID=?, "
            + "CourseCode=?, "
            + "CourseName=?, "
            + "Duration=?, "
            + "Description=? "
            + "WHERE CourseID=?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, facultyID);
        pst.setString(2, courseCode);
        pst.setString(3, courseName);
        pst.setString(4, duration);
        pst.setString(5, description);
        pst.setInt(6, courseID);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getCourseModules(int courseID) {

    String sql = "SELECT m.* "
               + "FROM Modules m "
               + "INNER JOIN CourseModule cm "
               + "ON m.ModuleID = cm.ModuleID "
               + "WHERE cm.CourseID=? "
               + "ORDER BY m.ModuleCode";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, courseID);

        return pst.executeQuery();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
}
