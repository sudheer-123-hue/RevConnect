package com.revconnect.service;

import java.util.List;

import com.revconnect.dao.CommentDAO;
import com.revconnect.dao.NotificationDAO;
import com.revconnect.dao.PostDAO;
import com.revconnect.dao.UserDAO;
import com.revconnect.model.Comment;   

public class CommentService {

    private CommentDAO dao = new CommentDAO();
    private PostDAO postDao = new PostDAO();
    private UserDAO userDao = new UserDAO();
    private NotificationDAO notificationDao = new NotificationDAO();

    public boolean addComment(Comment comment) {

        boolean status = dao.addComment(comment);

        if (status) {

            int postId = comment.getPostId();
            int commenterId = comment.getUserId();

            int postOwnerId = postDao.getPostOwnerId(postId);

            String commenterName =
                userDao.getUserById(commenterId).getName();

            // Send notification
            notificationDao.addNotification(
                postOwnerId,
                commenterName + " commented on your post"
            );
        }

        return status;
    }

    public List<Comment> getComments(int postId) {
        return dao.getCommentsByPost(postId);
    }

    public boolean deleteMyComment(int commentId, int userId) {
        return dao.deleteComment(commentId, userId); //  OK
    }

    public int getCommentCount(int postId) {
        return dao.getCommentCountByPostId(postId);
    }
}
