package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

import com.revconnect.util.DBConnectionUtil;

public class ConnectionDAO {

    public boolean sendRequest(int senderId, int receiverId) {
        boolean status = false;
        try {
            Connection con = DBConnectionUtil.getConnection();
            String sql =
              "INSERT INTO connections(sender_id, receiver_id, status) VALUES (?, ?, 'PENDING')";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);

            ps.executeUpdate();
            status = true;

        } catch (Exception e) {
            System.out.println("Request already sent or invalid user.");
        }
        return status;
    }
    
    
    public List<Integer> getPendingRequests(int userId) {
        List<Integer> senders = new ArrayList<>();
        try {
            Connection con = DBConnectionUtil.getConnection();
            String sql =
              "SELECT sender_id FROM connections WHERE receiver_id = ? AND status = 'PENDING'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                senders.add(rs.getInt("sender_id"));
            }
        } catch (Exception e) {

            System.out.println("Failed to fetch pending requests: " + e.getMessage());

        }
        return senders;
    }
    
    
    public boolean acceptRequest(int senderId, int receiverId) {
        try {
            Connection con = DBConnectionUtil.getConnection();
            String sql =
              "UPDATE connections SET status='ACCEPTED' WHERE sender_id=? AND receiver_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);

            return ps.executeUpdate() > 0;
            } catch (Exception e) {

            System.out.println("Failed to accept request: " + e.getMessage());

        }
        return false;
    }

    public boolean rejectRequest(int senderId, int receiverId) {
        try {
            Connection con = DBConnectionUtil.getConnection();
            String sql =
              "UPDATE connections SET status='REJECTED' WHERE sender_id=? AND receiver_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {

            System.out.println("Failed to reject request: " + e.getMessage());

        }
        return false;
    }
    
    
    public void deleteConnectionsByUserId(int userId) {
        String sql =
          "DELETE FROM connections WHERE sender_id = ? OR receiver_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Failed to delete user connections: " + e.getMessage());
        }

    }
    
    public List<String> getPendingRequestsWithDetails(int receiverId) {

        List<String> list = new ArrayList<>();

        String sql =
            "SELECT u.user_id, u.name " +
            "FROM connections c " +
            "JOIN users u ON c.sender_id = u.user_id " +
            "WHERE c.receiver_id = ? AND c.status = 'PENDING'";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, receiverId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("user_id");
                String name = rs.getString("name");

                list.add("From: " + name + " (ID: " + id + ")");
            }

        } catch (Exception e) {

            System.out.println("Failed to load pending request details: " + e.getMessage());

        }

        return list;
    }
 // GET MY CONNECTIONS
    public List<String> getMyConnections(int userId) {

        List<String> list = new ArrayList<>();

        String sql =
            "SELECT u.user_id, u.name " +
            "FROM connections c " +
            "JOIN users u " +
            "ON (c.sender_id = u.user_id OR c.receiver_id = u.user_id) " +
            "WHERE (c.sender_id = ? OR c.receiver_id = ?) " +
            "AND c.status = 'ACCEPTED' " +
            "AND u.user_id != ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ps.setInt(3, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("user_id");
                String name = rs.getString("name");

                list.add(name + " (ID: " + id + ")");
            }

        } catch (Exception e) {

            System.out.println("Failed to load connections: " + e.getMessage());

        }

        return list;
    }
    
 // REMOVE CONNECTION
    public boolean removeConnection(int user1, int user2) {

        String sql =
            "DELETE FROM connections " +
            "WHERE status='ACCEPTED' " +
            "AND ((sender_id=? AND receiver_id=?) " +
            "OR (sender_id=? AND receiver_id=?))";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user1);
            ps.setInt(2, user2);
            ps.setInt(3, user2);
            ps.setInt(4, user1);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to remove connection: " + e.getMessage());

        }

        return false;
    }




}

