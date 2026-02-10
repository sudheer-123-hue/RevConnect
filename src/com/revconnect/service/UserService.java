package com.revconnect.service;

import java.util.List;

import com.revconnect.dao.UserDAO;
import com.revconnect.dao.ProfileDAO;
import com.revconnect.dao.PostDAO;
import com.revconnect.dao.CommentDAO;
import com.revconnect.dao.LikeDAO;
import com.revconnect.dao.ConnectionDAO;
import com.revconnect.dao.NotificationDAO;

import com.revconnect.model.User;
import com.revconnect.model.Profile;

public class UserService {

    private UserDAO userDao = new UserDAO();
    private ProfileDAO profileDao = new ProfileDAO();
    private PostDAO postDao = new PostDAO();
    private CommentDAO commentDao = new CommentDAO();
    private LikeDAO likeDao = new LikeDAO();
    private ConnectionDAO connectionDao = new ConnectionDAO();
    private NotificationDAO notificationDao = new NotificationDAO(); //  ADDED

    public User getUser(int userId) {
        return userDao.getUserById(userId);
    }

    public Profile getProfile(int userId) {
        return profileDao.getProfileByUserId(userId);
    }

    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    // PERMANENT DELETE (FINAL & CORRECT)
    public boolean deleteUserPermanently(int userId) {

        //  notifications FIRST
        notificationDao.deleteNotificationsByUserId(userId);

        // 2ï¸? post-related (likes & comments on user's posts)
        likeDao.deleteLikesByPostOwner(userId);
        commentDao.deleteCommentsByPostOwner(userId);

        // 3ï¸?direct user relations
        likeDao.deleteLikesByUserId(userId);
        commentDao.deleteCommentsByUserId(userId);
        connectionDao.deleteConnectionsByUserId(userId);

        // 4ï¸? posts
        postDao.deletePostsByUserId(userId);

        // 5ï¸? profile
        profileDao.deleteProfileByUserId(userId);

        // 6ï¸? user LAST
        return userDao.deleteUserPermanently(userId);
    }
    public List<User> getAllExcept(int userId) {
        return userDao.getAllExcept(userId);
    }
 // CHANGE PASSWORD
    public boolean changePassword(int userId,
                                  String oldPass,
                                  String newPass) {

        return userDao.changePassword(userId, oldPass, newPass);
    }
    
    public String getSecurityQuestion(String email) {
        return userDao.getSecurityQuestion(email);
    }

    public boolean resetPassword(String email,
                                 String answer,
                                 String newPass) {

        return userDao.resetPassword(email, answer, newPass);
    }

 // SEARCH USERS
    public List<User> searchUsers(String keyword) {
        return userDao.searchUsersByName(keyword);
    }

  
 // SEARCH USERS BY NAME
    public List<User> searchUsersByName(String keyword) {
        return userDao.searchUsersByName(keyword);
    }
    public boolean changePrivacy(int userId, boolean isPrivate) {
        return userDao.updatePrivacy(userId, isPrivate);
    }


}
