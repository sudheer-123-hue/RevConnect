package com.revconnect.controller;

import java.util.List;
import com.revconnect.model.User;
import com.revconnect.service.NotificationService;

public class NotificationController {

    NotificationService service = new NotificationService();

    public void viewNotifications(User user) {

        List<String> list =
            service.getNotifications(user.getUserId());

        if (list.isEmpty()) {
            System.out.println("No notifications.");
        } else {

            System.out.println("\n--- NOTIFICATIONS ---");

            for (String msg : list) {
                System.out.println(msg);
            }

            //  THIS LINE IS CRITICAL
            service.markAllAsRead(user.getUserId());

            System.out.println("All notifications marked as read.");
        }
    }

}
