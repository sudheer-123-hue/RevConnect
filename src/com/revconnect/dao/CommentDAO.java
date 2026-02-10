package com.revconnect.dao;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.revconnect.util.DBConnectionUtil;


import com.revconnect.model.Comment;

public class CommentDAO {

	public boolean addComment(Comment comment) {
	    boolean status = false;
	    Connection con = null;
	    PreparedStatement ps = null;

	    try {
	        con = DBConnectionUtil.getConnection();

	        String sql =
	            "INSERT INTO comments(post_id, user_id, comment_text) VALUES (?, ?, ?)";

	        ps = con.prepareStatement(sql);
	        ps.setInt(1, comment.getPostId());
	        ps.setInt(2, comment.getUserId());
	        ps.setString(3, comment.getCommentText());

	        status = ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (ps != null) ps.close();
	            if (con != null) con.close();
	        } catch (Exception e) {}
	    }
	    return status;
	}


    public List<Comment> getCommentsByPost(int postId) {
        List<Comment> list = new ArrayList<>();
        try {
            Connection con = DBConnectionUtil.getConnection();
            String sql =
              "SELECT * FROM comments WHERE post_id=? ORDER BY created_at";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, postId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Comment c = new Comment();
                c.setCommentId(rs.getInt("comment_id"));
                c.setPostId(rs.getInt("post_id"));
                c.setUserId(rs.getInt("user_id"));
                c.setCommentText(rs.getString("comment_text"));
                c.setCreatedAt(rs.getDate("created_at"));
                list.add(c);
            }
        } catch (Exception e) {
            System.out.println("Error while fetching comments for post: " + e.getMessage());
        }
        return list;
    }
    
    public boolean deletePost(int postId, int userId) {
        boolean status = false;
        try {
            Connection con = DBConnectionUtil.getConnection();

            // 1. delete likes
            PreparedStatement ps1 =
                con.prepareStatement("DELETE FROM likes WHERE post_id = ?");
            ps1.setInt(1, postId);
            ps1.executeUpdate();

            // 2. delete comments
            PreparedStatement ps2 =
                con.prepareStatement("DELETE FROM comments WHERE post_id = ?");
            ps2.setInt(1, postId);
            ps2.executeUpdate();

            // 3. delete post
            PreparedStatement ps3 =
                con.prepareStatement(
                    "DELETE FROM posts WHERE post_id = ? AND user_id = ?"
                );
            ps3.setInt(1, postId);
            ps3.setInt(2, userId);

            status = ps3.executeUpdate() > 0;

        } catch (Exception e) {
        	System.out.println("Database connection error: " + e.getMessage());        }
        return status;
    }
    
    
    public void deleteCommentsByUserId(int userId) {
        String sql = "DELETE FROM comments WHERE user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        }catch (Exception e) {
                System.out.println("Failed to delete user's comments: " + e.getMessage());
            }

    }
    
    public void deleteCommentsByPostOwner(int userId) {

        String sql =
          "DELETE c FROM comments c " +
          "JOIN posts p ON c.post_id = p.post_id " +
          "WHERE p.user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
 // COUNT COMMENTS BY POST
    public int getCommentCountByPostId(int postId) {

        String sql = "SELECT COUNT(*) FROM comments WHERE post_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Failed to get comment count: " + e.getMessage());
        }


        return 0;
    }


 // DELETE COMMENTS BY POST
    public boolean deleteComment(int commentId, int userId) {

        String sql =
            "DELETE FROM comments WHERE comment_id = ? AND user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, commentId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Failed to delete comment: " + e.getMessage());
        }


        return false;
    }
 // DELETE COMMENTS BY POST (WHEN POST IS DELETED)
    public void deleteCommentsByPostId(int postId) {

        String sql = "DELETE FROM comments WHERE post_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Failed to delete comments for this post: " + e.getMessage());
        }

    }




}
