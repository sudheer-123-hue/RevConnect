package com.revconnect.controller;

import java.util.List;

import com.revconnect.model.Notification;
import com.revconnect.model.User;
import com.revconnect.service.NotificationService;

public class NotificationController {

    NotificationService service = new NotificationService();

    public void viewNotifications(User user) {

        //  Changed from List<String> to List<Notification>
        List<Notification> list =
            service.getNotifications(user.getUserId());

        if (list.isEmpty()) {

            System.out.println("No notifications.");

        } else {

            System.out.println("\n--- NOTIFICATIONS ---");

            // Print message from object
            for (Notification n : list) {
                System.out.println(n.getMessage());
            }

            //  Mark all as read
            service.markAllAsRead(user.getUserId());

            System.out.println("All notifications marked as read.");
        }
    }
}
