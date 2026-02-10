package com.revconnect.service;

import java.util.List;

import com.revconnect.dao.FollowDAO;

public class FollowService {

    private FollowDAO dao = new FollowDAO();

    // FOLLOW
    public boolean followUser(int followerId, int followingId) {

        return dao.follow(followerId, followingId);
    }

    // UNFOLLOW
    public boolean unfollowUser(int followerId, int followingId) {

        return dao.unfollow(followerId, followingId);
    }

    // GET FOLLOWERS
    public List<String> getFollowers(int userId) {

        return dao.getFollowers(userId);
    }

    // GET FOLLOWING
    public List<String> getFollowing(int userId) {

        return dao.getFollowing(userId);
    }
}
