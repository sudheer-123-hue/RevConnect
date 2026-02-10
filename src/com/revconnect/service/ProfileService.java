package com.revconnect.service;

import com.revconnect.dao.ProfileDAO;
import com.revconnect.model.Profile;

public class ProfileService {

    ProfileDAO dao = new ProfileDAO();

    public boolean createProfile(Profile profile) {
        return dao.createProfile(profile);
    }

    public Profile getProfile(int userId) {
        return dao.getProfileByUserId(userId);
    }
 // UPDATE PROFILE
    public boolean updateProfile(Profile profile) {
        return dao.updateProfile(profile);
    }

}
