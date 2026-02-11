package com.revconnect.service;

import java.util.List;


import com.revconnect.dao.LikeDAO;
import com.revconnect.dao.NotificationDAO;
import com.revconnect.dao.PostDAO;
import com.revconnect.dao.UserDAO;

public class LikeService {
	private LikeDAO likeDao = new LikeDAO();
    private LikeDAO dao = new LikeDAO();
    private PostDAO postDao = new PostDAO();
    private UserDAO userDao = new UserDAO();
    private NotificationDAO notificationDao = new NotificationDAO();

    public boolean likePost(int postId, int userId) {

        // 1ï¸? Try to like post
        boolean liked = dao.likePost(postId, userId);

        // 2ï¸? If like successful â†’ send notification
        if (liked) {

            int postOwnerId = postDao.getPostOwnerId(postId);

            // Prevent self-notification
            if (postOwnerId != userId) {

                String likerName =
                    userDao.getUserById(userId).getName();

                notificationDao.addNotification(
                    postOwnerId,
                    likerName + " liked your post"
                );
            }
        }

        return liked;
    }

    // ANALYTICS SUPPORT
    public int getLikeCount(int postId) {
        return dao.getLikeCountByPostId(postId);
    }
    public boolean unlikePost(int userId, int postId) {

        if (!likeDao.isPostLiked(userId, postId)) {
            System.out.println("You have not liked this post.");
            return false;
        }

        return likeDao.unlikePost(userId, postId);
    }
    public List<Integer> getLikedPosts(int userId) {
        return likeDao.getLikedPostIds(userId);
    }

}

