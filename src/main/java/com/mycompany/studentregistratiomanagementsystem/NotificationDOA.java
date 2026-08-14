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
public class NotificationDOA {
    public static int createNotification(String title,
                                     String message,
                                     int createdBy) {

    int notificationID = -1;

    String sql = "INSERT INTO Notifications(Title, Message, CreatedBy) "
               + "VALUES(?,?,?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        pst.setString(1, title);
        pst.setString(2, message);
        pst.setInt(3, createdBy);

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();

        if(rs.next()){
            notificationID = rs.getInt(1);
        }

    } catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return notificationID;
}
    
    public static boolean sendNotification(int notificationID,
                                       String studentID){

    String sql = "INSERT INTO StudentNotifications(NotificationID, StudentID, ReadStatus) "
               + "VALUES(?,?,false)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setInt(1, notificationID);
        pst.setString(2, studentID);

        return pst.executeUpdate() > 0;

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean sendNotificationToAll(int notificationID){

    String sql =
        "INSERT INTO StudentNotifications(NotificationID, StudentID, ReadStatus) " +
        "SELECT ?, StudentID, false FROM Students";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setInt(1, notificationID);

        return pst.executeUpdate() > 0;

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static ResultSet getNotifications(String studentID){

    String sql =
        "SELECT " +
        "n.NotificationID, " +
        "n.Title, " +
        "n.Message, " +
        "n.CreatedAt, " +
        "sn.ReadStatus " +
        "FROM Notifications n " +
        "INNER JOIN StudentNotifications sn " +
        "ON n.NotificationID = sn.NotificationID " +
        "WHERE sn.StudentID=? " +
        "ORDER BY n.CreatedAt DESC";

    try{

        Connection conn = DBConnection.getConnection();

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, studentID);

        return pst.executeQuery();

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return null;
}
    
    public static boolean markAsRead(int notificationID,
                                 String studentID){

    String sql =
        "UPDATE StudentNotifications " +
        "SET ReadStatus=true " +
        "WHERE NotificationID=? AND StudentID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setInt(1, notificationID);
        pst.setString(2, studentID);

        return pst.executeUpdate() > 0;

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean deleteNotification(int notificationID){

    String sql =
        "DELETE FROM Notifications WHERE NotificationID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setInt(1, notificationID);

        return pst.executeUpdate() > 0;

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static boolean notificationExists(int notificationID,
                                         String studentID){

    String sql =
        "SELECT * FROM StudentNotifications " +
        "WHERE NotificationID=? AND StudentID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setInt(1, notificationID);
        pst.setString(2, studentID);

        ResultSet rs = pst.executeQuery();

        return rs.next();

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
    public static int unreadNotifications(String studentID){

    String sql =
        "SELECT COUNT(*) FROM StudentNotifications " +
        "WHERE StudentID=? AND ReadStatus=false";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setString(1, studentID);

        ResultSet rs = pst.executeQuery();

        if(rs.next()){
            return rs.getInt(1);
        }

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return 0;
}
    
    public static boolean deleteStudentNotification(int notificationID,
                                                String studentID){

    String sql =
        "DELETE FROM StudentNotifications " +
        "WHERE NotificationID=? AND StudentID=?";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement pst = conn.prepareStatement(sql)){

        pst.setInt(1, notificationID);
        pst.setString(2, studentID);

        return pst.executeUpdate() > 0;

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    return false;
}
    
}
