package com.example.studentconnectapp;

public class LoginResponse {
    public boolean success;
    public String message;
    public  User user;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public User getUser() {
        return user;
    }
}
