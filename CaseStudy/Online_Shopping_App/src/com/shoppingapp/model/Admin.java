package com.shoppingapp.model;

public class Admin extends User {

    public Admin(int userId, String username, String email) {
        super(userId, username, email);
    }

    @Override
    public String toString() {
        return "Admin [ID=" + userId + ", Name=" + username + ", Email=" + email + "]";
    }
}
