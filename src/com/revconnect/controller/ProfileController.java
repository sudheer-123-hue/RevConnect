package com.revconnect.controller;

import java.util.Scanner;

import com.revconnect.model.Profile;
import com.revconnect.model.User;
import com.revconnect.service.ProfileService;

public class ProfileController {

    ProfileService profileService = new ProfileService();
    Scanner sc = new Scanner(System.in);

    public void manageProfile(User user) {

        Profile profile = profileService.getProfile(user.getUserId());

        if (profile == null) {

            System.out.println("No profile found. Create profile now.");

            System.out.print("Enter Bio: ");
            String bio = sc.nextLine();

            System.out.print("Enter Location: ");
            String location = sc.nextLine();

            System.out.print("Enter Website: ");
            String website = sc.nextLine();

            System.out.print("Enter Profile Pic Path: ");
            String pic = sc.nextLine();

            Profile newProfile = new Profile();

            newProfile.setUserId(user.getUserId());
            newProfile.setBio(bio);
            newProfile.setLocation(location);
            newProfile.setWebsite(website);
            newProfile.setProfilePic(pic);

            // ONLY FOR CREATOR / BUSINESS
            if (user.getUserType().equalsIgnoreCase("CREATOR") ||
                user.getUserType().equalsIgnoreCase("BUSINESS")) {

                System.out.print("Enter Category: ");
                newProfile.setCategory(sc.nextLine());

                System.out.print("Enter Contact: ");
                newProfile.setContact(sc.nextLine());

                System.out.print("Enter Address: ");
                newProfile.setAddress(sc.nextLine());

                System.out.print("Enter Business Hours: ");
                newProfile.setBusinessHours(sc.nextLine());
            }

            boolean status = profileService.createProfile(newProfile);

            if (status) {
                System.out.println("Profile Created Successfully!");
            } else {
                System.out.println("Profile Creation Failed.");
            }

        } else {

            System.out.println("----- Your Profile -----");
            System.out.println("Bio: " + profile.getBio());
            System.out.println("Location: " + profile.getLocation());
            System.out.println("Website: " + profile.getWebsite());

            // Show extra info for creators/business
            if (user.getUserType().equalsIgnoreCase("CREATOR") ||
                user.getUserType().equalsIgnoreCase("BUSINESS")) {

                System.out.println("Category: " + profile.getCategory());
                System.out.println("Contact: " + profile.getContact());
                System.out.println("Address: " + profile.getAddress());
                System.out.println("Business Hours: " + profile.getBusinessHours());
            }
        }
    }
 // ================= EDIT PROFILE =================
    public void editProfile(User user) {

        Profile profile =
            profileService.getProfile(user.getUserId());

        if (profile == null) {
            System.out.println("No profile found. Please create profile first.");
            return;
        }

        sc.nextLine(); // clear buffer

        System.out.println("\n--- Edit Profile ---");

        System.out.print("Enter New Bio (leave blank to keep same): ");
        String bio = sc.nextLine();

        System.out.print("Enter New Location (leave blank to keep same): ");
        String location = sc.nextLine();

        System.out.print("Enter New Website (leave blank to keep same): ");
        String website = sc.nextLine();

        System.out.print("Enter New Profile Pic Path (leave blank to keep same): ");
        String pic = sc.nextLine();

        // Update only if user entered something
        if (!bio.isEmpty()) profile.setBio(bio);
        if (!location.isEmpty()) profile.setLocation(location);
        if (!website.isEmpty()) profile.setWebsite(website);
        if (!pic.isEmpty()) profile.setProfilePic(pic);

        boolean status =
            profileService.updateProfile(profile);

        if (status) {
            System.out.println("Profile updated successfully.");
        } else {
            System.out.println("Profile update failed.");
        }
    }

}
