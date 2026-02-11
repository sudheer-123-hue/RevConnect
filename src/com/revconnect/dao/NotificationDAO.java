package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revconnect.model.Notification;
import com.revconnect.util.DBConnectionUtil;

public class NotificationDAO {

    // ================= ADD NOTIFICATION =================
    public void addNotification(int userId, String message) {

        String sql =
            "INSERT INTO notifications (user_id, message, is_read) VALUES (?, ?, false)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, message);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Failed to add notification: " + e.getMessage());
        }
    }

    // ================= VIEW NOTIFICATIONS =================
    public List<Notification> getNotifications(int userId) {

        List<Notification> list = new ArrayList<>();

        String sql =
            "SELECT * FROM notifications WHERE user_id=? ORDER BY created_at DESC";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // SET FIRST
            ps.setInt(1, userId);

            //  THEN EXECUTE
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Notification n = new Notification();

                n.setNotificationId(rs.getInt("notification_id"));
                n.setUserId(rs.getInt("user_id"));
                n.setMessage(rs.getString("message"));
                n.setCreatedAt(rs.getTimestamp("created_at"));

                list.add(n);
            }

        } catch (Exception e) {
            System.out.println("Failed to load notifications: " + e.getMessage());
        }

        return list;
    }

    // ================= MARK ALL AS READ =================
    public void markAllAsRead(int userId) {

        String sql =
            "UPDATE notifications SET is_read = true WHERE user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Failed to mark notifications as read: " + e.getMessage());
        }
    }

    // ================= DELETE NOTIFICATIONS (ACCOUNT DELETE) =================
    public void deleteNotificationsByUserId(int userId) {

        String sql = "DELETE FROM notifications WHERE user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Failed to delete notifications: " + e.getMessage());
        }
    }

    // ================= DELETE CONNECTION REQUEST NOTIFICATIONS =================
    public void deleteConnectionRequestNotification(int userId) {

        String sql =
            "DELETE FROM notifications " +
            "WHERE user_id = ? AND message LIKE '%connection request%'";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(
                "Failed to delete connection request notifications: " + e.getMessage()
            );
        }
    }
 // COUNT UNREAD NOTIFICATIONS
  
 // ================= COUNT UNREAD NOTIFICATIONS =================
    public int getUnreadCount(int userId) {

        String sql =
            "SELECT COUNT(*) FROM notifications WHERE user_id=? AND is_read=false";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // .SET FIRST
            ps.setInt(1, userId);

            //  EXECUTE
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Failed to get unread count: " + e.getMessage());
        }

        return 0;
    }

}
