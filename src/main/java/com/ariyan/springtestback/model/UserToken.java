package com.ariyan.springtestback.model;

public class UserToken {

    private String email;
    private String password;
    private String tokenID;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTokenID() {
        return tokenID;
    }

    public void setTokenID(String tokenID) {
        this.tokenID = tokenID;
    }

    @Override
    public String toString() {
        return "UserToken{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", tokenID='" + tokenID + '\'' +
                '}';
    }
}
