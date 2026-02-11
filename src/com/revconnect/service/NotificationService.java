package com.revconnect.service;

import java.util.List;

import com.revconnect.dao.NotificationDAO;
import com.revconnect.model.Notification;

public class NotificationService {

    private NotificationDAO dao = new NotificationDAO();

    // ADD NOTIFICATION
    public void notifyUser(int userId, String message) {
        dao.addNotification(userId, message);
    }

    // GET ALL NOTIFICATIONS
    public List<Notification> getNotifications(int userId) {
        return dao.getNotifications(userId);
    }

    //  COUNT UNREAD NOTIFICATIONS (THIS WAS MISSING)
    public int getUnreadCount(int userId) {
        return dao.getUnreadCount(userId);
    }

    // MARK ALL AS READ
    public void markAllAsRead(int userId) {
        dao.markAllAsRead(userId);
    }

    // DELETE CONNECTION REQUEST NOTIFICATIONS
    public void clearConnectionRequestNotifications(int userId) {
        dao.deleteConnectionRequestNotification(userId);
    }
}
