package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import com.revconnect.model.User;
import com.revconnect.util.DBConnectionUtil;

public class UserDAO {

    // ================= REGISTER =================
    public boolean registerUser(User user) {  //insert user into userrs table

        String sql =
            "INSERT INTO users " +
            "(name,email,password,user_type,security_question,security_answer,is_private) " +
            "VALUES (?,?,?,?,?,?,false)"; //false taken default is publc

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) { //prevent sql injection

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail().trim().toLowerCase());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getUserType());
            ps.setString(5, user.getSecurityQuestion());
            ps.setString(6, user.getSecurityAnswer());

            return ps.executeUpdate() > 0;  //1 inserted  0failed

        } catch (Exception e) {

            System.out.println("Failed to register user: " + e.getMessage());

        }

        return false;
    }

    // ================= LOGIN =================
    public User login(String email, String password) {

        User user = null;

        String sql =
            "SELECT * FROM users WHERE email=? AND password=?"; //set email password

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Set values first
            ps.setString(1, email.trim().toLowerCase());
            ps.setString(2, password);

            // Then execute
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    user = new User();

                    user.setUserId(rs.getInt("user_id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setUserType(rs.getString("user_type"));
                    user.setPrivate(rs.getBoolean("is_private"));
                }
            }

        } catch (Exception e) {

            System.out.println("Login failed: " + e.getMessage());

        }

        return user;
    }


 // ================= GET USER BY ID =================
    public User getUserById(int userId) {

        User user = null;

        String sql = "SELECT * FROM users WHERE user_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //  SET FIRST
            ps.setInt(1, userId);

            // THEN EXECUTE
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setUserType(rs.getString("user_type"));
                user.setPrivate(rs.getBoolean("is_private"));
            }

        } catch (Exception e) {

            System.out.println("Failed to load user: " + e.getMessage());

        }

        return user;
    }


    // ================= GET ALL USERS =================
    public List<User> getAllUsers() {    //10 and 25 usign purpose

        List<User> list = new ArrayList<>();

        String sql =
            "SELECT user_id,name,email,user_type,is_private FROM users";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setUserType(rs.getString("user_type"));
                u.setPrivate(rs.getBoolean("is_private"));

                list.add(u);
            }

        } catch (Exception e) {

            System.out.println("Failed to load users: " + e.getMessage());

        }

        return list;
        
    }

    // ================= DELETE USER =================
    public boolean deleteUserPermanently(int userId) {  //one id taking

        String sql = "DELETE FROM users WHERE user_id=?"; 

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;  //unique id deleted

        } catch (SQLException e) {

            System.out.println("Failed to delete user: " + e.getMessage());

        }

        return false;
    }

 // ================= GET ALL EXCEPT ME =================
    public List<User> getAllExcept(int userId) {

        List<User> list = new ArrayList<>();

        String sql =
            "SELECT user_id,name FROM users WHERE user_id!=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //  Set parameter
            ps.setInt(1, userId);

            // Execute WITHOUT sql
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User u = new User();

                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));

                list.add(u);
            }

        } catch (Exception e) {

            System.out.println("Failed to load users list: " + e.getMessage());

        }

        return list;
    }


    // ================= CHANGE PASSWORD =================
    public boolean changePassword(int userId,
                                  String oldPass,
                                  String newPass) {

        String sql =
            "UPDATE users SET password=? WHERE user_id=? AND password=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPass);
            ps.setInt(2, userId);
            ps.setString(3, oldPass);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to change password: " + e.getMessage());

        }

        return false;
    }

    // ================= GET SECURITY QUESTION =================
    public String getSecurityQuestion(String email) {

        String sql =
            "SELECT security_question FROM users " +
            "WHERE TRIM(LOWER(email))=TRIM(LOWER(?))";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery(sql)) {

            ps.setString(1, email.trim().toLowerCase());

            if (rs.next()) {
                return rs.getString("security_question");
            }

        } catch (Exception e) {

            System.out.println("Failed to get security question: " + e.getMessage());

        }

        return null;
    }

    // ================= RESET PASSWORD =================
    public boolean resetPassword(String email,
                                 String answer,
                                 String newPass) { //from user taking

        String sql =
            "UPDATE users SET password=? " +
            "WHERE TRIM(LOWER(email))=TRIM(LOWER(?)) " +
            "AND security_answer=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPass);
            ps.setString(2, email.trim().toLowerCase());
            ps.setString(3, answer);

            return ps.executeUpdate() > 0;  // 1 update  0failed

        } catch (Exception e) {

            System.out.println("Failed to reset password: " + e.getMessage());

        }

        return false;
    }

    // ================= SEARCH =================

    public List<User> searchUsersByName(String keyword) {

        List<User> list = new ArrayList<>();

        String sql =
            "SELECT user_id, name, email, user_type, is_private " +
            "FROM users WHERE name LIKE ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //  SET PARAMETER
            ps.setString(1, "%" + keyword + "%");

            //  EXECUTE (NO sql here)
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User u = new User();

                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setUserType(rs.getString("user_type"));
                u.setPrivate(rs.getBoolean("is_private"));

                list.add(u);
            }

        } catch (Exception e) {
            System.out.println("Failed to search users: " + e.getMessage());
        }

        return list;
    }


    // ================= UPDATE PRIVACY =================
    public boolean updatePrivacy(int userId, boolean isPrivate) {

        String sql =
            "UPDATE users SET is_private=? WHERE user_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, isPrivate);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to update privacy: " + e.getMessage());

        }

        return false;
    }
}
