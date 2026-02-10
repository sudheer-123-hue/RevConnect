package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revconnect.util.DBConnectionUtil;

public class FollowDAO {

    // FOLLOW USER
    public boolean follow(int followerId, int followingId) {

        String sql =
            "INSERT INTO followers (follower_id, following_id) VALUES (?, ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, followerId);
            ps.setInt(2, followingId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false; // already followed
        }
    }

    // UNFOLLOW
    public boolean unfollow(int followerId, int followingId) {

        String sql =
            "DELETE FROM followers WHERE follower_id=? AND following_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, followerId);
            ps.setInt(2, followingId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to unfollow user: " + e.getMessage());

        }

        return false;
    }

    // GET FOLLOWERS
    public List<String> getFollowers(int userId) {

        List<String> list = new ArrayList<>();

        String sql =
            "SELECT u.user_id, u.name " +
            "FROM followers f " +
            "JOIN users u ON f.follower_id = u.user_id " +
            "WHERE f.following_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(
                    rs.getString("name") +
                    " (ID: " + rs.getInt("user_id") + ")"
                );
            }

        } catch (Exception e) {

            System.out.println("Failed to load followers: " + e.getMessage());

        }

        return list;
    }

    // GET FOLLOWING
    public List<String> getFollowing(int userId) {

        List<String> list = new ArrayList<>();

        String sql =
            "SELECT u.user_id, u.name " +
            "FROM followers f " +
            "JOIN users u ON f.following_id = u.user_id " +
            "WHERE f.follower_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(
                    rs.getString("name") +
                    " (ID: " + rs.getInt("user_id") + ")"
                );
            }

        } catch (Exception e) {

            System.out.println("Failed to load following list: " + e.getMessage());

        }

        return list;
    }
}
