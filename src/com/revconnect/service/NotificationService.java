package com.revconnect.service;

import java.util.List;
import com.revconnect.dao.NotificationDAO;

public class NotificationService {

    private NotificationDAO dao = new NotificationDAO();

    // ADD NOTIFICATION
    public void notifyUser(int userId, String message) {
        dao.addNotification(userId, message);
    }

    // GET ALL NOTIFICATIONS
    public List<String> getNotifications(int userId) {
        return dao.getNotifications(userId);
    }

    // COUNT UNREAD NOTIFICATIONS
    public int getUnreadCount(int userId) {
        return dao.getUnreadCount(userId);
    }
    public void markAllAsRead(int userId) {
        dao.markAllAsRead(userId);
    }
    public void clearConnectionRequestNotifications(int userId) {
        dao.deleteConnectionRequestNotification(userId);
    }

}
