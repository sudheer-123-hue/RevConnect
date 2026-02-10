package com.revconnect.controller;

import java.util.Scanner;


import com.revconnect.model.User;
import com.revconnect.service.AuthService;

public class AuthController {

    private AuthService authService = new AuthService(); //talk to service layer
    private Scanner sc = new Scanner(System.in); //input 

    // ================= LOGIN =================
    public User loginMenu() {

        sc.nextLine(); // remove extra enter

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        User user = authService.login(email, password); //send data to service

        if (user != null) {
            System.out.println("Login Successful! Welcome " + user.getName());
        } else {
            System.out.println("Invalid Credentials");
        }

        return user;
    }

    // ================= REGISTER =================
    public void registerMenu() {

        sc.nextLine(); // CLEAR BUFFER (VERY IMPORTANT)

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.println("Select User Type:");
        System.out.println("1. Personal");
        System.out.println("2. Creator");
        System.out.println("3. Business");

        int choice = sc.nextInt();
        sc.nextLine(); // clear buffer

        String type = "PERSONAL";

        if (choice == 2) type = "CREATOR";
        else if (choice == 3) type = "BUSINESS";

        // Security Question
        System.out.print("Enter Security Question: ");
        String question = sc.nextLine();

        System.out.print("Enter Security Answer: ");
        String answer = sc.nextLine();

        User user = new User();   // filling data inside creatign object

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setUserType(type);
        user.setSecurityQuestion(question);
        user.setSecurityAnswer(answer);

        boolean status = authService.register(user); //saves in db

        if (status) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
    
 // ================= FORGOT PASSWORD =================
    public void forgotPassword() {

        sc.nextLine(); // clear buffer

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String question =
            authService.getSecurityQuestion(email); //fetch question

        if (question == null) {
            System.out.println("Email not found.");
            return;
        }

        System.out.println("Security Question:");
        System.out.println(question);

        System.out.print("Answer: ");
        String answer = sc.nextLine();

        System.out.print("New Password: ");
        String newPass = sc.nextLine();

        boolean status =
            authService.resetPassword(email, answer, newPass);

        if (status) {
            System.out.println("Password reset successful.");
        } else {
            System.out.println("Wrong answer. Password not changed.");
        }
    }

}
