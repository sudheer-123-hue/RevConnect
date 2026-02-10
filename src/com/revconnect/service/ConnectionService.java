package com.revconnect.service;

import java.util.List;

import com.revconnect.dao.ConnectionDAO;
import com.revconnect.dao.UserDAO;

public class ConnectionService {

    // DAO OBJECTS
    private ConnectionDAO dao = new ConnectionDAO();
    private UserDAO userDao = new UserDAO();

    // SERVICE
    private NotificationService notificationService =
            new NotificationService();

    // SEND REQUEST + NOTIFICATION
    public boolean sendRequest(int senderId, int receiverId) {

        boolean status = dao.sendRequest(senderId, receiverId);

        if (status) {

            String senderName =
                userDao.getUserById(senderId).getName();

            notificationService.notifyUser(
                receiverId,
                senderName + " sent you a connection request"
            );
        }

        return status;
    }

    // GET PENDING IDS
    public List<Integer> getPendingRequests(int userId) {
        return dao.getPendingRequests(userId);
    }

    // ACCEPT REQUEST
    public boolean acceptRequest(int senderId, int receiverId) {

        boolean status = dao.acceptRequest(senderId, receiverId);

        if (status) {

            // Clear old request notification
            notificationService
                .clearConnectionRequestNotifications(receiverId);

            // Send accepted notification to sender
            String receiverName =
                userDao.getUserById(receiverId).getName();

            notificationService.notifyUser(
                senderId,
                receiverName + " accepted your connection request"
            );
        }

        return status;
    }


    // REJECT REQUEST
    public boolean rejectRequest(int senderId, int receiverId) {

        boolean status = dao.rejectRequest(senderId, receiverId);

        if (status) {
            notificationService
                .clearConnectionRequestNotifications(receiverId);
        }

        return status;
    }

    // WITH DETAILS
    public List<String> getPendingRequestsWithDetails(int userId) {
        return dao.getPendingRequestsWithDetails(userId);
    }
 // VIEW CONNECTIONS
    public List<String> getMyConnections(int userId) {
        return dao.getMyConnections(userId);
    }
 // REMOVE CONNECTION
    public boolean removeConnection(int user1, int user2) {
        return dao.removeConnection(user1, user2);
    }
    public boolean changePrivacy(int userId, boolean isPrivate) {
        return userDao.updatePrivacy(userId, isPrivate);
    }



}
