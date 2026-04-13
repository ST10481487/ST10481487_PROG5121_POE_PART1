/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

import java.util.Scanner;

/**
 *
 * @author Mc Donald
 */
public class Quickchat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Registration
        System.out.println("=== Register User ===");

        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter Cellphone Number (with +27): ");
        String cellphone = input.nextLine();

        // Assuming 'login' class is within the same package (com.mycompany.quickchat)
        login user = new login(firstName, lastName, username, password, cellphone);

        String registrationMessage = user.registerUser();
        System.out.println(registrationMessage);

        // Only allow login if registration is successful
        if (registrationMessage.equals("User has been registered successfully.")) {

            System.out.println("\n=== Login ===");

            System.out.print("Enter Username: ");
            String loginUsername = input.nextLine();

            System.out.print("Enter Password: ");
            String loginPassword = input.nextLine();

            boolean loginStatus = user.logInUser(loginUsername, loginPassword);

            System.out.println(user.returnLoginStatus(loginStatus));
        }

        input.close();
    }
}

