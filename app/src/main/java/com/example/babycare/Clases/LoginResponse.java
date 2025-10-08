package com.example.babycare.Clases;


import com.example.babycare.Clases.User;

import java.util.List;

public class LoginResponse {
    private boolean successful;
    private String token;
    private List<User> message;

    // Getters y setters
    public boolean isSuccessful() {
        return successful;
    }
    public void setSuccessful(boolean successfull) { this.successful = successfull; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public List<User> getMessage() { return message; }
    public void setMessage(List<User> message) { this.message = message; }
}

