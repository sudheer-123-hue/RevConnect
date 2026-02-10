package com.revconnect.controller;

import java.util.List;
import java.util.Scanner;

import com.revconnect.model.User;
import com.revconnect.service.FollowService;
import com.revconnect.service.UserService;

public class FollowController {

    private FollowService service = new FollowService();
    private UserService userService = new UserService();

    private Scanner sc = new Scanner(System.in);

    // FOLLOW USER
    public void followUser(User user) {

        List<User> users = userService.getAllUsers();

        System.out.println("\n--- Users List ---");

        for (User u : users) {

            if (u.getUserId() != user.getUserId()) {

                System.out.println(
                    u.getName() +
                    " (ID: " + u.getUserId() +
                    ", " + u.getUserType() + ")"
                );
            }
        }

        System.out.print("Enter User ID to Follow: ");
        int id = sc.nextInt();

        boolean status =
            service.followUser(user.getUserId(), id);

        if (status) {
            System.out.println("Followed successfully.");
        } else {
            System.out.println("Already following / Invalid.");
        }
    }

    // UNFOLLOW
    public void unfollowUser(User user) {

        System.out.print("Enter User ID to Unfollow: ");
        int id = sc.nextInt();

        boolean status =
            service.unfollowUser(user.getUserId(), id);

        if (status) {
            System.out.println("Unfollowed successfully.");
        } else {
            System.out.println("Not following.");
        }
    }

    // VIEW FOLLOWERS
    public void viewFollowers(User user) {

        List<String> list =
            service.getFollowers(user.getUserId());

        if (list.isEmpty()) {
            System.out.println("No followers yet.");
            return;
        }

        System.out.println("\n--- Followers ---");

        for (String s : list) {
            System.out.println(s);
        }
    }

    // VIEW FOLLOWING
    public void viewFollowing(User user) {

        List<String> list =
            service.getFollowing(user.getUserId());

        if (list.isEmpty()) {
            System.out.println("Not following anyone.");
            return;
        }

        System.out.println("\n--- Following ---");

        for (String s : list) {
            System.out.println(s);
        }
    }
}
