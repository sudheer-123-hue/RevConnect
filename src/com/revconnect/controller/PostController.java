package com.revconnect.controller;

import java.util.List;
import java.util.ArrayList;

import java.util.Scanner;

import com.revconnect.model.Post;
import com.revconnect.model.User;
import com.revconnect.service.CommentService;
import com.revconnect.service.LikeService;
import com.revconnect.service.PostService;
import com.revconnect.service.UserService;


public class PostController {  //object created 
	private PostService postService = new PostService();

	UserService userService = new UserService(); //ppst owner info
    PostService service = new PostService(); // to post db
    Scanner sc = new Scanner(System.in); // take input

   //create post 
    public void createPost(User user) {

        System.out.print("Enter post content: ");
        String content = sc.nextLine();

        Post post = new Post();
        post.setContent(content);
        post.setUserId(user.getUserId());

        // STEP 3 LOGIC: POST TYPE
        if (user.getUserType().equalsIgnoreCase("CREATOR") ||
            user.getUserType().equalsIgnoreCase("BUSINESS")) {

            System.out.println("Select Post Type:");
            System.out.println("1. Normal Post");
            System.out.println("2. Promotional Post");

            int typeChoice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (typeChoice == 2) {
                post.setPostType("PROMOTIONAL");
            } else {
                post.setPostType("NORMAL");
            }

        } else {
            // PERSONAL user
            post.setPostType("NORMAL");
            System.out.println("Personal users can create only NORMAL posts.");
        }
        
        
       //send service dao to db
        boolean status = service.createPost(post); // ✅ FIXED

        if (status) {
            System.out.println("Post created successfully.");
        } else {
            System.out.println("Failed to create post.");
        }
    }

    // view posts
    public void viewMyPosts(User user) { //get my posts only
        List<Post> posts = service.getMyPosts(user.getUserId());
        int count = 1;
        for (Post p : posts) {
            System.out.println(
                "Post #" + count + " | [" + p.getCreatedAt() + "] " +p.getContent() +
                " [" + p.getPostType() + "]"
            );
            count++;
        }
    }
    // view feed means all see
    public void viewFeed(User user) {

        List<Post> posts = service.getFeed(); // all posts
        LikeService likeService = new LikeService();
        CommentService commentService = new CommentService();

        System.out.println("\n--- FEED ---");

        for (Post p : posts) {

            User owner = userService.getUser(p.getUserId());

            // Skip if user deleted
            if (owner == null) {
                continue;
            }

            // Skip private posts of others
            if (owner.isPrivate() && owner.getUserId() != user.getUserId()) {
                continue;
            }

            int likeCount = likeService.getLikeCount(p.getPostId());
            int commentCount = commentService.getCommentCount(p.getPostId());

            System.out.println("----------------------------------");
            System.out.println(
                "Post ID: " + p.getPostId() +
                " | [" + p.getCreatedAt() + "]"
            );

            // Handle repost display
            if ("REPOST".equals(p.getPostType())) {

                System.out.println("Reposted: " + p.getContent());
                System.out.println(
                    "(Original Post ID: " + p.getOriginalPostId() + ")"
                );

            } else {

                System.out.println(p.getContent());
            }

            System.out.println("[" + p.getPostType() + "]");

            System.out.println(
                "Likes: " + likeCount +
                " | Comments: " + commentCount
            );

            System.out.println("----------------------------------");
        }

        System.out.println("Use the SAME Post ID shown above for Like/Comment.");
    }



    public void deletePost(User user) {

        // Step 1: Show only my posts
        List<Post> posts =
            service.getMyPosts(user.getUserId());

        if (posts.isEmpty()) {
            System.out.println("You have no posts to delete.");
            return;
        }

        System.out.println("\n--- Your Posts ---");

        for (Post p : posts) {
            System.out.println(
                "ID: " + p.getPostId() +
                " | " + p.getContent()
            );
        }

        // Step 2: Ask which post to delete
        System.out.print("\nEnter Post ID to delete: ");
        int postId = sc.nextInt();
        sc.nextLine(); // clear buffer

        // Step 3: Delete
        if (service.deleteMyPost(postId, user.getUserId())) {
            System.out.println("Post deleted successfully.");
        } else {
            System.out.println("You can delete only your own posts.");
        }
    }

    
    
 // VIEW POST ANALYTICS (CREATOR/BUSINESS)
    public void viewPostAnalytics(User user) {

        // Only creator/business
        if (!(user.getUserType().equalsIgnoreCase("CREATOR")
            || user.getUserType().equalsIgnoreCase("BUSINESS"))) {
            System.out.println("Only Creator/Business users can view analytics.");
            return;
        }

        List<Post> posts =
            service.getPostsForAnalytics(user.getUserId());

        if (posts.isEmpty()) {
            System.out.println("No posts found.");
            return;
        }

        System.out.println("\n--- POST ANALYTICS ---");

        for (Post p : posts) {

            int likes =
                service.getLikeCount(p.getPostId());

            int comments =
                service.getCommentCount(p.getPostId());

            System.out.println("Post ID   : " + p.getPostId());
            System.out.println("Content   : " + p.getContent());
            System.out.println("Likes     : " + likes);
            System.out.println("Comments  : " + comments);
            System.out.println("--------------------------");
        }
    }
 // EDIT POST

    public void editPost(User user) {

        // Step 1: Show only my posts
        List<Post> posts = service.getMyPosts(user.getUserId());
        if (posts.isEmpty()) {
            System.out.println("You have no posts to edit.");
            return;
        }

        System.out.println("\n--- Your Posts ---");

        for (Post p : posts) {
            System.out.println(
                "ID: " + p.getPostId() +
                " | " + p.getContent()
            );
        }

        // Step 2: Ask which one
        System.out.print("\nEnter Post ID to Edit: ");
        int postId = sc.nextInt();
        sc.nextLine(); // clear buffer

        // Step 3: New content
        System.out.print("Enter New Content: ");
        String newContent = sc.nextLine();

        // Step 4: Update
        boolean status =
            service.editMyPost(postId, user.getUserId(), newContent);

        if (status) {
            System.out.println("Post updated successfully.");
        } else {
            System.out.println("You can edit only your own posts.");
        }
    }

 // VIEW PERSONALIZED FEED
    public void viewPersonalizedFeed(User user) {

        List<Post> posts =
            service.getPersonalizedFeed(user.getUserId());

        if (posts.isEmpty()) {
            System.out.println("No posts in your feed yet.");
            return;
        }

        System.out.println("\n--- Your Feed ---");

        for (Post p : posts) {

            System.out.println(
                "Post ID: " + p.getPostId() +
                " | " + p.getContent() +
                " | " + p.getCreatedAt()
            );

            System.out.println("----------------------------------");
        }
    }
    public void repost(User user) {

        // Show feed first
        List<Post> posts = service.getFeed();
        UserService userService = new UserService();

        System.out.println("\n--- Select a Post to Repost ---");

        List<Integer> validPostIds = new ArrayList<>();

        for (Post p : posts) {

            User owner = userService.getUser(p.getUserId());

            // Skip deleted users
            if (owner == null) continue;

            // Skip private posts of others
            if (owner.isPrivate() && owner.getUserId() != user.getUserId()) {
                continue;
            }

            // Skip reposts
            if ("REPOST".equals(p.getPostType())) continue;

            System.out.println(
                "Post ID: " + p.getPostId() +
                " | " + p.getContent()
            );

            validPostIds.add(p.getPostId());
        }

        if (validPostIds.isEmpty()) {
            System.out.println("No posts available to repost.");
            return;
        }

        System.out.print("\nEnter Post ID to repost: ");
        int postId = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (!validPostIds.contains(postId)) {
            System.out.println("Invalid Post ID.");
            return;
        }

        boolean success =
            service.repost(user.getUserId(), postId);

        if (success) {
            System.out.println("Post shared successfully.");
        } else {
            System.out.println("Unable to share post.");
        }
    }

    


}