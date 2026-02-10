package com.revconnect.controller;

import java.util.List;
import java.util.Scanner;

import com.revconnect.model.User;
import com.revconnect.service.ConnectionService;
import com.revconnect.service.NotificationService;
import com.revconnect.service.UserService;

public class ConnectionController {

    ConnectionService service = new ConnectionService();
    NotificationService notificationService = new NotificationService();
    UserService userService = new UserService();   // ✅ ADDED

    Scanner sc = new Scanner(System.in);

    // SEND REQUEST
    public void sendRequest(User user) {

        List<User> users =
            userService.getAllExcept(user.getUserId());

        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        System.out.println("\n--- Available Users ---");

        for (User u : users) {
            System.out.println(
                u.getName() + " (ID: " + u.getUserId() + ")"
            );
        }

        System.out.print("\nEnter User ID to Send Request: ");
        int receiverId = sc.nextInt();

        boolean status =
            service.sendRequest(user.getUserId(), receiverId);

        if (status) {
            System.out.println("Connection request sent.");
        } else {
            System.out.println("Request failed / Already sent.");
        }
    }

    // VIEW & HANDLE REQUESTS
    public void viewAndHandleRequests(User user) {

        List<String> requests =
            service.getPendingRequestsWithDetails(user.getUserId());

        if (requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        System.out.println("\n--- Pending Connection Requests ---");

        for (String r : requests) {
            System.out.println(r);
        }

        System.out.print("\nEnter Sender ID to Accept/Reject: ");
        int senderId = sc.nextInt();

        System.out.println("1. Accept");
        System.out.println("2. Reject");

        int choice = sc.nextInt();

        if (choice == 1) {
            service.acceptRequest(senderId, user.getUserId());
            System.out.println("Connection accepted.");
        }
        else if (choice == 2) {
            service.rejectRequest(senderId, user.getUserId());
            System.out.println("Connection rejected.");
        }
    }

    // VIEW MY CONNECTIONS
    public void viewMyConnections(User user) {

        List<String> list =
            service.getMyConnections(user.getUserId());

        if (list.isEmpty()) {
            System.out.println("You have no connections yet.");
            return;
        }

        System.out.println("\n--- My Connections ---");

        for (String s : list) {
            System.out.println(s);
        }
    }
 // REMOVE CONNECTION
    public void removeConnection(User user) {

        List<String> list =
            service.getMyConnections(user.getUserId());

        if (list.isEmpty()) {
            System.out.println("No connections to remove.");
            return;
        }

        System.out.println("\n--- My Connections ---");

        for (String s : list) {
            System.out.println(s);
        }

        System.out.print("\nEnter ID to Remove: ");
        int otherId = sc.nextInt();

        boolean status =
            service.removeConnection(user.getUserId(), otherId);

        if (status) {
            System.out.println("Connection removed.");
        } else {
            System.out.println("Invalid ID.");
        }
    }

}
