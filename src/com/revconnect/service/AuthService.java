package com.revconnect.service;

import com.revconnect.model.User;
import com.revconnect.dao.UserDAO;

public class AuthService {

    private UserDAO dao = new UserDAO(); //create object

    public User login(String email, String password) {

        User user = dao.login(email, password); 

        if (user != null) {
            System.out.println("User login successful: " + email);
        } else {
            System.out.println("Login failed for email: " + email);
        }

        return user;
    }

    public boolean register(User user) {

        boolean status = dao.registerUser(user);

        if (status) {
            System.out.println("New user registered: " + user.getEmail());
        } else {
            System.out.println("User registration failed: " + user.getEmail());
        }

        return status;
    }

    public String getSecurityQuestion(String email) {
        return dao.getSecurityQuestion(email);
    }

    public boolean resetPassword(String email,
                                 String answer,
                                 String newPass) {

        return dao.resetPassword(email, answer, newPass);
    }
}
