package com.revconnect.service;

import java.util.List;

import com.revconnect.dao.*;
import com.revconnect.model.Profile;
import com.revconnect.model.User;

public class UserService {

    private UserDAO userDao = new UserDAO();
    private ProfileDAO profileDao = new ProfileDAO();
    private PostDAO postDao = new PostDAO();
    private CommentDAO commentDao = new CommentDAO();
    private LikeDAO likeDao = new LikeDAO();
    private ConnectionDAO connectionDao = new ConnectionDAO();
    private NotificationDAO notificationDao = new NotificationDAO();


    // ================= PASSWORD VALIDATION =================
    private boolean isValidPassword(String password) {

        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (char ch : password.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } 
            else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } 
            else if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        return hasUpper && hasLower && hasDigit;
    }


    // ================= REGISTER =================
    public boolean registerUser(User user) {

        if (!isValidPassword(user.getPassword())) {

            System.out.println(
                "Password must be at least 8 characters, " +
                "contain 1 uppercase, 1 lowercase, and 1 digit."
            );

            return false;
        }

        return userDao.registerUser(user);
    }


    // ================= GET USER =================
    public User getUser(int userId) {
        return userDao.getUserById(userId);
    }

    public Profile getProfile(int userId) {
        return profileDao.getProfileByUserId(userId);
    }

    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }


    // ================= DELETE USER =================
    public boolean deleteUserPermanently(int userId) {

        notificationDao.deleteNotificationsByUserId(userId);

        likeDao.deleteLikesByPostOwner(userId);
        commentDao.deleteCommentsByPostOwner(userId);

        likeDao.deleteLikesByUserId(userId);
        commentDao.deleteCommentsByUserId(userId);
        connectionDao.deleteConnectionsByUserId(userId);

        postDao.deletePostsByUserId(userId);

        profileDao.deleteProfileByUserId(userId);

        return userDao.deleteUserPermanently(userId);
    }


    public List<User> getAllExcept(int userId) {
        return userDao.getAllExcept(userId);
    }


    // ================= CHANGE PASSWORD =================
    public boolean changePassword(int userId,
                                  String oldPass,
                                  String newPass) {

        if (!isValidPassword(newPass)) {

            System.out.println(
                "Password must be at least 8 characters, " +
                "contain 1 uppercase, 1 lowercase, and 1 digit."
            );

            return false;
        }

        return userDao.changePassword(userId, oldPass, newPass);
    }


    // ================= SECURITY QUESTION =================
    public String getSecurityQuestion(String email) {
        return userDao.getSecurityQuestion(email);
    }


    // ================= RESET PASSWORD =================
    public boolean resetPassword(String email,
                                 String answer,
                                 String newPass) {

        if (!isValidPassword(newPass)) {

            System.out.println(
                "Password must be at least 8 characters, " +
                "contain 1 uppercase, 1 lowercase, and 1 digit."
            );

            return false;
        }

        return userDao.resetPassword(email, answer, newPass);
    }


    // ================= SEARCH =================
    public List<User> searchUsers(String keyword) {
        return userDao.searchUsersByName(keyword);
    }

    public List<User> searchUsersByName(String keyword) {
        return userDao.searchUsersByName(keyword);
    }


    // ================= PRIVACY =================
    public boolean changePrivacy(int userId, boolean isPrivate) {
        return userDao.updatePrivacy(userId, isPrivate);
    }

}
