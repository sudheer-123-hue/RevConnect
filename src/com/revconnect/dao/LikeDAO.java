package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.revconnect.util.DBConnectionUtil;

public class LikeDAO {

	public boolean likePost(int postId, int userId) {

	    String checkSql =
	        "SELECT 1 FROM likes WHERE post_id = ? AND user_id = ?";
	    String insertSql =
	        "INSERT INTO likes (post_id, user_id) VALUES (?, ?)";

	    try (Connection con = DBConnectionUtil.getConnection();
	         PreparedStatement checkPs = con.prepareStatement(checkSql)) {

	        // 1ï¸? Check if already liked
	        checkPs.setInt(1, postId);
	        checkPs.setInt(2, userId);
	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {
	            // already liked
	            return false;
	        }

	        // 2ï¸? Insert like
	        try (PreparedStatement insertPs =
	                 con.prepareStatement(insertSql)) {

	            insertPs.setInt(1, postId);
	            insertPs.setInt(2, userId);
	            insertPs.executeUpdate();
	            return true;
	        }

	    }  catch (Exception e) {

	        System.out.println("Failed to like post: " + e.getMessage());

	    }
	    return false;
	}


	public void deleteLikesByUserId(int userId) {
	    String sql = "DELETE FROM likes WHERE user_id = ?";

	    try (Connection con = DBConnectionUtil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, userId);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void deleteLikesByPostOwner(int userId) {

	    String sql =
	      "DELETE l FROM likes l " +
	      "JOIN posts p ON l.post_id = p.post_id " +
	      "WHERE p.user_id = ?";

	    try (Connection con = DBConnectionUtil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, userId);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public int getLikeCountByPostId(int postId) {

	    String sql = "SELECT COUNT(*) FROM likes WHERE post_id = ?";

	    try (Connection con = DBConnectionUtil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, postId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt(1);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return 0;
	}
	// DELETE LIKES BY POST
	public void deleteLikesByPostId(int postId) {

	    String sql = "DELETE FROM likes WHERE post_id=?";

	    try (Connection con = DBConnectionUtil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, postId);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}




}
