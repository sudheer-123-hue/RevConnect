package com.revconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revconnect.model.Profile;
import com.revconnect.util.DBConnectionUtil;

public class ProfileDAO {

    // GET PROFILE
    public Profile getProfileByUserId(int userId) {

        Profile profile = null;

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(
                     "SELECT * FROM profiles WHERE user_id=?")) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                profile = new Profile();

                profile.setProfileId(rs.getInt("profile_id"));
                profile.setUserId(rs.getInt("user_id"));
                profile.setBio(rs.getString("bio"));
                profile.setLocation(rs.getString("location"));
                profile.setWebsite(rs.getString("website"));
                profile.setProfilePic(rs.getString("profile_pic"));
                profile.setCategory(rs.getString("category"));
                profile.setContact(rs.getString("contact"));
                profile.setAddress(rs.getString("address"));
                profile.setBusinessHours(rs.getString("business_hours"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return profile;
    }

    // CREATE PROFILE
    public boolean createProfile(Profile profile) {

        String sql =
            "INSERT INTO profiles " +
            "(user_id,bio,location,website,category,contact,address,business_hours) " +
            "VALUES (?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, profile.getUserId());
            ps.setString(2, profile.getBio());
            ps.setString(3, profile.getLocation());
            ps.setString(4, profile.getWebsite());
            ps.setString(5, profile.getCategory());
            ps.setString(6, profile.getContact());
            ps.setString(7, profile.getAddress());
            ps.setString(8, profile.getBusinessHours());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // DELETE PROFILE
    public boolean deleteProfileByUserId(int userId) {

        String sql = "DELETE FROM profiles WHERE user_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
 // UPDATE PROFILE
    public boolean updateProfile(Profile profile) {

        String sql =
            "UPDATE profiles SET " +
            "bio=?, location=?, website=?, profile_pic=?, " +
            "category=?, contact=?, address=?, business_hours=? " +
            "WHERE user_id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, profile.getBio());
            ps.setString(2, profile.getLocation());
            ps.setString(3, profile.getWebsite());
            ps.setString(4, profile.getProfilePic());

            ps.setString(5, profile.getCategory());
            ps.setString(6, profile.getContact());
            ps.setString(7, profile.getAddress());
            ps.setString(8, profile.getBusinessHours());

            ps.setInt(9, profile.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}
