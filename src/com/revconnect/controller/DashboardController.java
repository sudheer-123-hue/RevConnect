package com.revconnect.controller;

import java.util.Scanner;

import com.revconnect.model.User;
import com.revconnect.service.NotificationService;

public class DashboardController {

    PostController postController = new PostController();
    LikeController likeController = new LikeController();
    CommentController commentController = new CommentController();
    UserController userController = new UserController();
    ConnectionController connectionController = new ConnectionController();
    NotificationController notificationController = new NotificationController();
    FollowController followController = new FollowController();
    ProfileController profileController = new ProfileController();

    NotificationService notificationService = new NotificationService();

    Scanner sc = new Scanner(System.in);

    public void showDashboard(User user) {

        // Load profile after login
        profileController.manageProfile(user);

        while (true) {

            // Show unread notifications
            int unreadCount =
                notificationService.getUnreadCount(user.getUserId());

            if (unreadCount > 0) {
                System.out.println(
                    "\n You have " + unreadCount + " unread notifications\n"
                );
            }

            System.out.println("1. Create Post");
            System.out.println("2. View My Posts");
            System.out.println("3. View Feed");
            System.out.println("4. Delete My Post");
            System.out.println("5. Edit My Post");
            System.out.println("6. Like a Post");
            System.out.println("7. Comment on Post");
            System.out.println("8. View Comments");
            System.out.println("9. Delete My Comment");
            System.out.println("10. View User Profile");
            System.out.println("11. Send Connection Request");
            System.out.println("12. View Pending Connection Requests");
            System.out.println("13. Logout");
            System.out.println("14. View Notifications");
            System.out.println("15. Delete My Account");
            System.out.println("16. View My Connections");
            System.out.println("17. Remove Connection");
            System.out.println("18. View Post Analytics");
            System.out.println("19. Change Password");
            System.out.println("20. Follow User");
            System.out.println("21. Unfollow User");
            System.out.println("22. View Followers");
            System.out.println("23. View Following");
            System.out.println("24. Edit Profile");
            System.out.println("25. Search User");
            System.out.println("26. View Personalized Feed");
            System.out.println("27. Change Privacy Settings");
            System.out.println("28. Unlike a Post");
            System.out.println("29. Share / Repost Post");



            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    postController.createPost(user);
                    break;

                case 2:
                    postController.viewMyPosts(user);
                    break;

                case 3:
                    postController.viewFeed(user);
                    break;

                case 4:
                    postController.deletePost(user);
                    break;

                case 5:
                    postController.editPost(user);
                    break;

                case 6:
                    likeController.likePost(user.getUserId());
                    break;

                case 7:
                    commentController.addComment(user);
                    break;

                case 8:
                    commentController.viewComments();
                    break;

                case 9:
                    commentController.deleteComment(user);
                    break;

                case 10:
                    userController.viewUserProfile(user);
                    break;

                case 11:
                    connectionController.sendRequest(user);
                    break;

                case 12:
                    connectionController.viewAndHandleRequests(user);
                    break;

                case 13:
                    return; // logout

                case 14:
                    notificationController.viewNotifications(user);
                    break;

                case 15:
                    userController.deleteMyAccount(user);
                    return;

                case 16:
                    connectionController.viewMyConnections(user);
                    break;

                case 17:
                    connectionController.removeConnection(user);
                    break;

                case 18:
                    postController.viewPostAnalytics(user);
                    break;

                case 19:
                    userController.changePassword(user);
                    break;

                case 20:
                    followController.followUser(user);
                    break;

                case 21:
                    followController.unfollowUser(user);
                    break;

                case 22:
                    followController.viewFollowers(user);
                    break;

                case 23:
                    followController.viewFollowing(user);
                    break;

                case 24:
                    profileController.editProfile(user);
                    break;

                case 25:
                    userController.searchUser();
                    break;

                case 26:
                    postController.viewPersonalizedFeed(user);
                    break;

                case 27:
                    userController.changePrivacy(user);
                    break;
                case 28:
                    likeController.unlikePost(user.getUserId());
                    break;
                case 29:
                    postController.repost(user);
                    break;



                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
