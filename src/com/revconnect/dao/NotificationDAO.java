package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revconnect.util.DBConnectionUtil;

public class NotificationDAO {

    // ADD NOTIFICATION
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

    // GET NOTIFICATIONS
    public List<String> getNotifications(int userId) {

        List<String> list = new ArrayList<>();

        String sql =
            "SELECT message FROM notifications WHERE user_id=? ORDER BY created_at DESC";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ps.setInt(1, userId);

            while (rs.next()) {
                list.add(rs.getString("message"));
            }

        } catch (Exception e) {

            System.out.println("Failed to load notifications: " + e.getMessage());

        }

        return list;
    }

    // DELETE NOTIFICATIONS (FOR ACCOUNT DELETE)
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

    // COUNT UNREAD NOTIFICATIONS
    public int getUnreadCount(int userId) {

        String sql =
            "SELECT COUNT(*) FROM notifications WHERE user_id = ? AND is_read = false";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // SET FIRST
            ps.setInt(1, userId);

            // THEN EXECUTE
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (Exception e) {

            System.out.println("Failed to get unread count: " + e.getMessage());

        }

        return 0;
    }


    // MARK ALL AS READ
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

    // DELETE CONNECTION REQUEST NOTIFICATIONS
    public void deleteConnectionRequestNotification(int userId) {

        String sql =
            "DELETE FROM notifications " +
            "WHERE user_id = ? AND message LIKE '%connection request%'";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println("Failed to delete connection request notifications: "
                               + e.getMessage());

        }
    }
}
