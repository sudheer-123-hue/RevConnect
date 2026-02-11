package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revconnect.model.Post;
import com.revconnect.model.User;
import com.revconnect.service.UserService;
import com.revconnect.util.DBConnectionUtil;

public class PostDAO {

    // CREATE POST
    public boolean createPost(Post post) {

        String sql =
            "INSERT INTO posts(user_id, content, post_type) VALUES (?, ?, ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, post.getUserId());
            ps.setString(2, post.getContent());
            ps.setString(3, post.getPostType());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to create post: " + e.getMessage());

        }

        return false;
    }

    // VIEW MY POSTS
 // VIEW MY POSTS
    public List<Post> getPostsByUser(int userId) {

        List<Post> list = new ArrayList<>();

        String sql =
            "SELECT * FROM posts WHERE user_id=? ORDER BY created_at DESC";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //  Set parameter BEFORE execute
            ps.setInt(1, userId);

            //  Now execute
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Post p = new Post();

                p.setPostId(rs.getInt("post_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setContent(rs.getString("content"));
                p.setCreatedAt(rs.getDate("created_at"));
                p.setPostType(rs.getString("post_type"));

                list.add(p);
            }

        } catch (Exception e) {

            System.out.println("Failed to load user posts: " + e.getMessage());

        }

        return list;
    }


    // VIEW FEED
    public List<Post> getAllPosts() {

        List<Post> posts = new ArrayList<>();

        String sql = "SELECT * FROM posts ORDER BY created_at DESC";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Post post = new Post();

                post.setPostId(rs.getInt("post_id"));
                post.setUserId(rs.getInt("user_id"));
                post.setContent(rs.getString("content"));
                post.setPostType(rs.getString("post_type"));
                post.setCreatedAt(rs.getDate("created_at"));

                // THIS WAS MISSING
                Integer oid = (Integer) rs.getObject("original_post_id");
                post.setOriginalPostId(oid);

                posts.add(post);
            }

        } catch (Exception e) {
            System.out.println("Failed to load feed: " + e.getMessage());
        }

        return posts;
    }

    // DELETE POSTS BY USER
    public void deletePostsByUserId(int userId) {

        String sql = "DELETE FROM posts WHERE user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println("Failed to delete user posts: " + e.getMessage());

        }
    }

    // DELETE SINGLE POST
    public boolean deletePost(int postId, int userId) {

        String sql =
            "DELETE FROM posts WHERE post_id = ? AND user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to delete post: " + e.getMessage());

        }

        return false;
    }

   
 // GET POST OWNER
    public int getPostOwnerId(int postId) {

        String sql = "SELECT user_id FROM posts WHERE post_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // SET FIRST
            ps.setInt(1, postId);

            //  THEN EXECUTE
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }

        } catch (Exception e) {

            System.out.println("Failed to get post owner: " + e.getMessage());

        }

        return -1;
    }


    // UPDATE POST
    public boolean updatePost(int postId, int userId, String newContent) {

        String sql =
            "UPDATE posts SET content = ? WHERE post_id = ? AND user_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newContent);
            ps.setInt(2, postId);
            ps.setInt(3, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Failed to update post: " + e.getMessage());

        }

        return false;
    }


 // PERSONALIZED FEED
    public List<Post> getPersonalizedFeed(int userId) {

        List<Post> list = new ArrayList<>();

        String sql =
            "SELECT * FROM posts WHERE user_id IN (" +
            " SELECT receiver_id FROM connections " +
            " WHERE sender_id=? AND status='ACCEPTED' " +
            " UNION " +
            " SELECT sender_id FROM connections " +
            " WHERE receiver_id=? AND status='ACCEPTED' " +
            " UNION " +
            " SELECT ?" +
            ") ORDER BY created_at DESC";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //  SET FIRST (ALL 3)
            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ps.setInt(3, userId);

            // THEN EXECUTE
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Post p = new Post();

                p.setPostId(rs.getInt("post_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setContent(rs.getString("content"));
                p.setCreatedAt(rs.getDate("created_at"));
                p.setPostType(rs.getString("post_type"));

                list.add(p);
            }

        } catch (Exception e) {
            System.out.println("Failed to load personalized feed: " + e.getMessage());
        }

        return list;
    }

   
 // CHECK POST EXISTS
    public boolean isPostExists(int postId) {

        String sql = "SELECT 1 FROM posts WHERE post_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //  SET FIRST
            ps.setInt(1, postId);

            //  THEN EXECUTE
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println("Failed to check post existence: " + e.getMessage());

        }

        return false;
    }
 // REPOST / SHARE POST

    public boolean repost(int userId, int postId) {

        // 1. Get original post
        Post original = getPostById(postId);
        if (original == null) {
            return false;
        }

        String sql =
            "INSERT INTO posts (user_id, content, post_type, original_post_id) " +
            "VALUES (?, ?, 'REPOST', ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, original.getContent());
            ps.setInt(3, postId);   // THIS is the key

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Failed to repost: " + e.getMessage());
        }

        return false;
    }


    
    public Post getPostById(int postId) {

        String sql = "SELECT * FROM posts WHERE post_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Post p = new Post();
                p.setPostId(rs.getInt("post_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setContent(rs.getString("content"));
                p.setPostType(rs.getString("post_type"));
                p.setCreatedAt(rs.getDate("created_at"));
                Integer originalId = (Integer) rs.getObject("original_post_id");
                p.setOriginalPostId(originalId);

                return p;
            }

        } catch (Exception e) {
            System.out.println("Failed to load post: " + e.getMessage());
        }

        return null;
    }
    
    



}