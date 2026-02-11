package com.revconnect.controller;

import java.util.List;
import java.util.Scanner;

import com.revconnect.model.Profile;
import com.revconnect.model.User;
import com.revconnect.service.UserService;

public class UserController {

    // Service object
    private UserService service = new UserService();

    // Scanner object
    private Scanner sc = new Scanner(System.in);


    // ================= REGISTER =================
    public void register() {

        User user = new User();

        System.out.print("Enter Name: ");
        user.setName(sc.nextLine());

        System.out.print("Enter Email: ");
        user.setEmail(sc.nextLine());

        System.out.print("Enter Password: ");
        user.setPassword(sc.nextLine());

        System.out.println("Select User Type:");
        System.out.println("1. Personal");
        System.out.println("2. Creator");
        System.out.println("3. Business");
        System.out.print("Choice: ");

        int type = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (type == 2)
            user.setUserType("CREATOR");
        else if (type == 3)
            user.setUserType("BUSINESS");
        else
            user.setUserType("PERSONAL");

        System.out.print("Enter Security Question: ");
        user.setSecurityQuestion(sc.nextLine());

        System.out.print("Enter Security Answer: ");
        user.setSecurityAnswer(sc.nextLine());


        // ✅ IMPORTANT: Use Service (Password Validation Here)
        boolean status = service.registerUser(user);

        if (status) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }
    }


    // ================= VIEW PROFILE =================
    public void viewUserProfile(User loggedInUser) {

        showUsersList();

        System.out.print("\nEnter User ID: ");
        int userId = sc.nextInt();

        User user = service.getUser(userId);
        Profile profile = service.getProfile(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        // Privacy Check
        if (user.isPrivate() &&
            user.getUserId() != loggedInUser.getUserId()) {

            System.out.println("This profile is private.");
            return;
        }

        printUserProfile(user, profile);
    }


    // ================= CHANGE PASSWORD =================
    public void changePassword(User user) {

        System.out.print("Current Password: ");
        String oldPass = sc.next();

        System.out.print("New Password: ");
        String newPass = sc.next();

        System.out.print("Confirm Password: ");
        String confirm = sc.next();

        if (!newPass.equals(confirm)) {
            System.out.println("Passwords do not match.");
            return;
        }

        if (service.changePassword(user.getUserId(), oldPass, newPass)) {
            System.out.println("Password updated.");
        } else {
            System.out.println("Wrong password or weak password.");
        }
    }


    // ================= SEARCH USER =================
    public void searchUser() {

        System.out.print("Enter name to search: ");
        String key = sc.next();

        List<User> users = service.searchUsersByName(key);

        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        showUsers(users);
    }


    // ================= CHANGE PRIVACY =================
    public void changePrivacy(User user) {

        System.out.println("1. Public");
        System.out.println("2. Private");
        System.out.print("Enter choice: ");

        int ch = sc.nextInt();

        boolean isPrivate = (ch == 2);

        boolean result = service.changePrivacy(user.getUserId(), isPrivate);

        if (result) {
            user.setPrivate(isPrivate);
            System.out.println("Privacy updated successfully!");
        } else {
            System.out.println("Failed to update privacy!");
        }
    }


    // ================= DELETE ACCOUNT =================
    public void deleteMyAccount(User user) {

        System.out.print("Confirm delete (yes/no): ");
        String c = sc.next();

        if (!c.equalsIgnoreCase("yes")) {
            System.out.println("Cancelled.");
            return;
        }

        if (service.deleteUserPermanently(user.getUserId())) {
            System.out.println("Account deleted.");
            System.exit(0);
        } else {
            System.out.println("Delete failed.");
        }
    }


    // ================= HELPER METHODS =================

    private void showUsersList() {

        List<User> users = service.getAllUsers();

        System.out.println("\n--- USERS ---");

        showUsers(users);
    }

    private void showUsers(List<User> users) {

        for (User u : users) {

            String privacy = u.isPrivate() ? "PRIVATE" : "PUBLIC";

            System.out.println(
                u.getName() +
                " (ID: " + u.getUserId() +
                ", " + u.getUserType() +
                ", " + privacy + ")"
            );
        }
    }


    private void printUserProfile(User user, Profile profile) {

        System.out.println("\n--- PROFILE ---");

        System.out.println("Name : " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Type : " + user.getUserType());

        if (profile != null) {
            System.out.println("Bio     : " + profile.getBio());
            System.out.println("Location: " + profile.getLocation());
            System.out.println("Website : " + profile.getWebsite());
        }
    }
}
