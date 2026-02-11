package com.revconnect.service;

import java.util.List;


import com.revconnect.dao.LikeDAO;
import com.revconnect.dao.CommentDAO;


import com.revconnect.dao.PostDAO;
import com.revconnect.dao.UserDAO;
import com.revconnect.model.Post;
import com.revconnect.model.User;

public class PostService {
	private PostDAO postDao = new PostDAO();
	private UserDAO userDao = new UserDAO();

    private PostDAO dao = new PostDAO(); //post table
    private LikeDAO likeDao = new LikeDAO();  //like table 
    private CommentDAO commentDao = new CommentDAO(); //comment table


    public boolean createPost(Post post) { //databse saving
        return dao.createPost(post);
    }

    public List<Post> getMyPosts(int userId) {
        return dao.getPostsByUser(userId);
    }

    // FEED
    public List<Post> getFeed() {
        return dao.getAllPosts();
    }
    
    // GET POSTS FOR ANALYTICS
    public List<Post> getPostsForAnalytics(int userId) {
        return dao.getPostsByUser(userId);
    }
    
    // COUNT LIKES
    public int getLikeCount(int postId) {
        return likeDao.getLikeCountByPostId(postId);
    }

    // COUNT COMMENTS
    public int getCommentCount(int postId) {
        return commentDao.getCommentCountByPostId(postId);
    }
 // EDIT POST

    public boolean editMyPost(int postId, int userId, String newContent) {
        return dao.updatePost(postId, userId, newContent);
    }
    
 // PERSONALIZED FEED
    public List<Post> getPersonalizedFeed(int userId) {
        return dao.getPersonalizedFeed(userId);
    }

 // user delete means post liek comments
    public boolean deleteMyPost(int postId, int userId) {

        likeDao.deleteLikesByPostId(postId);
        commentDao.deleteCommentsByPostId(postId);

        return dao.deletePost(postId, userId);
    }
 
// 

    public boolean createPost(Post post, User user) {

        // Personal users → only NORMAL posts
        if (user.getUserType().equalsIgnoreCase("PERSONAL")) {
            post.setPostType("NORMAL");
        }

        // Creator / Business → allow PROMOTIONAL
        else {
            if (post.getPostType() == null) {
                post.setPostType("NORMAL");
            }
        }

        return dao.createPost(post);
    }


    public void viewAllPosts() {
        PostDAO postDAO = new PostDAO();
        List<Post> posts = postDAO.getAllPosts();

        for (Post post : posts) {
            System.out.println("Post ID: " + post.getPostId()
                + " | User: " + post.getUserName()
                + " | Text: " + post.getContent());
        }
    }


 // SHOW ALL POSTS IN FEED
    public void viewFeed() {

        List<Post> posts = dao.getAllPosts(); // use existing dao

        if (posts == null || posts.isEmpty()) {
            System.out.println("No posts available.");
            return;
        }

        System.out.println("----- All Posts -----");

        for (Post post : posts) {

            System.out.println(
                "Post ID: " + post.getPostId()
                + " | User: " + post.getUserName()
                + " | Content: " + post.getContent()
            );
        }

        System.out.println("----------------------");
    }
    public boolean isPostExists(int postId) {
        return dao.isPostExists(postId);
    }

    public boolean repost(int userId, int postId) {

        // 1. Post must exist
        Post post = postDao.getPostById(postId);
        if (post == null) {
            System.out.println("Post does not exist.");
            return false;
        }

        // 2. Owner must exist (same rule as feed)
        User owner = userDao.getUserById(post.getUserId());
        if (owner == null) {
            System.out.println("Cannot repost a deleted user's post.");
            return false;
        }

        // 3. Respect privacy
        if (owner.isPrivate() && owner.getUserId() != userId) {
            System.out.println("Cannot repost a private post.");
            return false;
        }

        // 4. Prevent reposting repost
        if ("REPOST".equals(post.getPostType())) {
            System.out.println("You cannot repost a repost.");
            return false;
        }

        return postDao.repost(userId, postId);
    }




}
