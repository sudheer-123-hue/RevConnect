package com.revconnect.controller;

import java.util.List;
import java.util.Scanner;

import com.revconnect.model.Comment;
import com.revconnect.model.User;
import com.revconnect.service.CommentService;

public class CommentController {

    CommentService service = new CommentService();
    Scanner sc = new Scanner(System.in);

    public void addComment(User user) {
        System.out.print("Enter Post ID to comment: ");
        int postId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter comment: ");
        String text = sc.nextLine();

        Comment c = new Comment();
        c.setPostId(postId);
        c.setUserId(user.getUserId());
        c.setCommentText(text);

        if (service.addComment(c)) {
            System.out.println("Comment added successfully.");
        }
    }

    public void viewComments() {
        System.out.print("Enter Post ID to view comments: ");
        int postId = sc.nextInt();

        List<Comment> comments = service.getComments(postId);
        System.out.println("--- COMMENTS ---");
        for (Comment c : comments) {
            System.out.println(
                "User " + c.getUserId() + ": " +
                c.getCommentText() + " [" + c.getCreatedAt() + "]"
            );
        }
    }
    public void deleteComment(User user) {
        System.out.print("Enter Comment ID to delete: ");
        int commentId = sc.nextInt();
        sc.nextLine();

        if (service.deleteMyComment(commentId, user.getUserId())) {
            System.out.println("Comment deleted successfully.");
        } else {
            System.out.println("You can delete only your own comments.");
        }
    }

}
