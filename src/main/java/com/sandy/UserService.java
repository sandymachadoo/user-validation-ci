package com.sandy;

public class UserService {

    public boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }

    public boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
}