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
public class StudentDOA {
    public static boolean insertStudent(
        String studentID,
        String userID,
        String firstName,
        String lastName,
        String gender,
        String dateOfBirth,
        String maritalStatus,
        Integer imageID,
        String idType,
        String employmentStatus) {

    String sql = "INSERT INTO Students "
            + "(StudentID, UserID, FirstName, LastName, Gender, "
            + "DateOfBirth, MaritalStatus, ImageID, IDType, EmploymentStatus) "
            + "VALUES (?,?,?,?,?,?,?,?,?,?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setString(2, userID);
        pst.setString(3, firstName);
        pst.setString(4, lastName);
        pst.setString(5, gender);
        pst.setString(6, dateOfBirth);
        pst.setString(7, maritalStatus);

        if (imageID == null)
            pst.setNull(8, java.sql.Types.INTEGER);
        else
            pst.setInt(8, imageID);

        pst.setString(9, idType);
        pst.setString(10, employmentStatus);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public static boolean insertContact(
        String whatsapp,
        String phone,
        String email) {

    String sql = "INSERT INTO Contacts(StudentID, Email, Phone) VALUES(?,?,?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        //pst.setString(1, studentID);
        pst.setString(2, email);
        pst.setString(3, phone);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public static boolean insertAddress(
        String studentID,
        String province,
        String city,
        String suburb) {

    String sql = "INSERT INTO Address(StudentID, Province, City, Suburb) VALUES(?,?,?,?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setString(2, province);
        pst.setString(3, city);
        pst.setString(4, suburb);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public static boolean insertNextOfKin(
        String studentID,
        String fullNames,
        String email,
        String phone) {

    String sql = "INSERT INTO NextOfKin(StudentID, FullNames, Email, Phone) VALUES(?,?,?,?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, studentID);
        pst.setString(2, fullNames);
        pst.setString(3, email);
        pst.setString(4, phone);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public static int insertProfileImage(String imageURL) {

    int imageID = -1;

    String sql = "INSERT INTO ProfileImages(ImageURL) VALUES(?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        pst.setString(1, imageURL);

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();

        if (rs.next()) {
            imageID = rs.getInt(1);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return imageID;
}
    
}
