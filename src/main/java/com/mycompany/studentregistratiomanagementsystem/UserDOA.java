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
public class UserDOA {
    public static int insertUser(int roleID,
                             String username,
                             String passwordHash,
                             String status) {

    int userID = -1;

    Connection conn = DBConnection.getConnection();

    try {

        String sql = "INSERT INTO Users(RoleID, Username, PasswordHash, Status) VALUES(?,?,?,?)";

        PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pst.setInt(1, roleID);
        pst.setString(2, username);
        pst.setString(3, passwordHash);
        pst.setString(4, status);

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();

        if (rs.next()) {
            userID = rs.getInt(1);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return userID;
}
    
    public static ResultSet login(String username,
                              String passwordHash,
                              String roleName) {

    Connection conn = DBConnection.getConnection();

    try {

        String sql = "SELECT u.*, r.RoleName " +
                     "FROM Users u " +
                     "INNER JOIN Role r ON u.RoleID = r.RoleID " +
                     "WHERE u.Username=? " +
                     "AND u.PasswordHash=? " +
                     "AND r.RoleName=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, username);
        pst.setString(2, passwordHash);
        pst.setString(3, roleName);

        return pst.executeQuery();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    
    public static void updateLastLogin(int userID) {

    Connection conn = DBConnection.getConnection();

    try {

        String sql = "UPDATE Users SET LastLogin = CURRENT_TIMESTAMP WHERE UserID=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, userID);

        pst.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }

}
    
    public static int getUserID(String username) {

    Connection conn = DBConnection.getConnection();

    try {

        String sql = "SELECT UserID FROM Users WHERE Username=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, username);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            return rs.getInt("UserID");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return -1;
}
    
    
    
}
