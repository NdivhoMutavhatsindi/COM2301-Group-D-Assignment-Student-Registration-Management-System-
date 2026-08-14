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
public class ModuleDOA {
    public static boolean insertModule(String moduleCode,
                                   String moduleName,
                                   int credits,
                                   String semester) {

    String sql = "INSERT INTO Modules(ModuleCode, ModuleName, Credits, Semester) VALUES(?,?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, moduleCode);
        pst.setString(2, moduleName);
        pst.setInt(3, credits);
        pst.setString(4, semester);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean registerModule(String studentID,
                                     int moduleID,
                                     int academicYear,
                                     String semester,
                                     String status) {

    String sql = "INSERT INTO ModuleRegistration(StudentID, ModuleID, AcademicYear, Semester, Status) "
               + "VALUES(?,?,?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setInt(2, moduleID);
        pst.setInt(3, academicYear);
        pst.setString(4, semester);
        pst.setString(5, status);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean updateModule(int moduleID,
                                   String moduleCode,
                                   String moduleName,
                                   int credits,
                                   String semester) {

    String sql = "UPDATE Modules SET "
               + "ModuleCode=?, "
               + "ModuleName=?, "
               + "Credits=?, "
               + "Semester=? "
               + "WHERE ModuleID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, moduleCode);
        pst.setString(2, moduleName);
        pst.setInt(3, credits);
        pst.setString(4, semester);
        pst.setInt(5, moduleID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean deleteModule(int moduleID) {

    String sql = "DELETE FROM Modules WHERE ModuleID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, moduleID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getAllModules() {

    String sql = "SELECT * FROM Modules ORDER BY ModuleCode";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getModuleByID(int moduleID) {

    String sql = "SELECT * FROM Modules WHERE ModuleID=?";

    try {

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, moduleID);

        return pst.executeQuery();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static ResultSet getRegisteredModules(String studentID) {

    String sql = "SELECT m.ModuleCode, m.ModuleName, "
               + "m.Credits, m.Semester, "
               + "mr.AcademicYear, mr.Status "
               + "FROM ModuleRegistration mr "
               + "INNER JOIN Modules m "
               + "ON mr.ModuleID = m.ModuleID "
               + "WHERE mr.StudentID=?";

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
    
    public static boolean isModuleRegistered(String studentID,
                                         int moduleID) {

    String sql = "SELECT * FROM ModuleRegistration "
               + "WHERE StudentID=? AND ModuleID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setInt(2, moduleID);

        ResultSet rs = pst.executeQuery();

        return rs.next();

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean unregisterModule(String studentID,
                                       int moduleID) {

    String sql = "DELETE FROM ModuleRegistration "
               + "WHERE StudentID=? AND ModuleID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setInt(2, moduleID);

        return pst.executeUpdate() > 0;

    } catch(SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
}
