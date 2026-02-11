package com.revconnect.controller;

import java.util.List;
import java.util.Scanner;
import com.revconnect.service.LikeService;
import com.revconnect.model.User;
import com.revconnect.service.PostService;

public class LikeController {
	private LikeService likeService = new LikeService();
    private LikeService service = new LikeService();
    private Scanner sc = new Scanner(System.in);

    // OLD METHOD (Optional - keep if used)
    public void likePost(User user) {

        System.out.print("Enter Post ID to like: ");
        int postId = sc.nextInt();

        boolean liked = service.likePost(postId, user.getUserId());

        if (liked) {
            System.out.println("Post liked successfully.");
        } else {
            System.out.println("You have already liked this post.");
        }
    }

    // NEW METHOD (Shows Feed First )
    public void likePost(int userId) {

        PostService postService = new PostService();

        System.out.println("----- Available Posts -----");
        postService.viewFeed();

        System.out.print("Enter Post ID to like: ");
        int postId = sc.nextInt();

        // CHECK POST EXISTS
        if (!postService.isPostExists(postId)) {
            System.out.println("Invalid Post ID!");
            return;
        }

        boolean liked = service.likePost(postId, userId);

        if (liked) {
            System.out.println("Post liked successfully.");
        } else {
            System.out.println("You have already liked this post.");
        }
    }
    public void unlikePost(int userId) {

        List<Integer> likedPosts = likeService.getLikedPosts(userId);

        if (likedPosts.isEmpty()) {
            System.out.println("You have not liked any posts.");
            return;
        }

        System.out.println("\n--- Your Liked Posts ---");

        for (int id : likedPosts) {
            System.out.println("Post ID: " + id);
        }

        System.out.print("\nEnter Post ID to unlike: ");
        int postId = sc.nextInt();

        if (!likedPosts.contains(postId)) {
            System.out.println("Invalid Post ID. Choose from the list.");
            return;
        }

        boolean success = likeService.unlikePost(userId, postId);

        if (success) {
            System.out.println("Post unliked successfully.");
        } else {
            System.out.println("Unable to unlike post.");
        }
    }



}
