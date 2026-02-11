package com.revconnect.main;

import java.util.Scanner;


import com.revconnect.controller.AuthController;
import com.revconnect.controller.ProfileController;
import com.revconnect.controller.DashboardController;
import com.revconnect.model.User;
import com.revconnect.controller.UserController;
public class RevConnectApp {

    public static void main(String[] args) {

        AuthController authController = new AuthController();
        ProfileController profileController = new ProfileController();
        DashboardController dashboardController = new DashboardController();
        UserController userController = new UserController();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("4. Forgot Password");

            int choice = sc.nextInt(); //only number enters
            sc.nextLine(); // CLEAR BUFFER (MUST)

            switch (choice) {

                case 1:		//call register menu 
                    userController.register();
                    break;

                case 2:
                    User user = authController.loginMenu();
                    if (user != null) {
                        dashboardController.showDashboard(user);
                    }
                    break;
                    

                case 3:
                    System.exit(0);

                case 4:
                    authController.forgotPassword();
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

    }
}

