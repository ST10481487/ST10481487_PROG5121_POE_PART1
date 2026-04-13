/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

/**
 *
 * @author Mc Donald
 */
public class login {
    private String username;
    private String password;
    private String cellphoneNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public login(String firstName, String lastName, String username, String password, String cellphoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellphoneNumber = cellphoneNumber;
    }

    // 1. Check Username
    public boolean checkUserName() {
        return username.length() >= 5 && username.length() <= 15 && username.contains("_");
    }

    // 2. Check Password Complexity
    public boolean checkPasswordComplexity() {
        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        if (password.length() < 8) {
            return false;
        }

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return hasUppercase && hasNumber && hasSpecial;
    }

    // 3. Check Cellphone Number (South Africa: +27)
    public boolean checkCellphoneNumber() {
        // Cellphone number must start with "+27" and be exactly 13 characters
        return cellphoneNumber.startsWith("+27") && cellphoneNumber.length() == 13;
    }

    // 4. Register User
    public String registerUser() {

        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure it contains an underscore and is between 5 to 15 characters.";
        }

        if (!checkPasswordComplexity()) {
            return "Password does not meet complexity requirements.";
        }

        if (!checkCellphoneNumber()) {
            return "Cellphone number is incorrectly formatted or missing international code.";
        }

        return "User has been registered successfully.";
    }

    // 5. Login User
    public boolean logInUser(String inputUsername, String inputPassword) {
        return this.username.equals(inputUsername) && this.password.equals(inputPassword);
    }

    // 6. Return Login Status
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
    
