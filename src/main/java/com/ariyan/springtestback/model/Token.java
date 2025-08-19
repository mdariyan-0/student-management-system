package com.ariyan.springtestback.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "session_token")
public class Token {

    @Id
    @Column(name = "token_id")
    private String token;
    @Column(name = "created_at")
    private long created;
    @Column(name = "expires_at")
    private long expired;
    @Column(name = "user_email")
    private String email;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public long getExpired() {
        return expired;
    }

    public void setExpired(long expired) {
        this.expired = expired;
    }

    public long getCreated() {
        return created;
    }

    public void setCreated(long created) {
        this.created = created;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Token{" +
                "token='" + token + '\'' +
                ", created=" + created +
                ", expired=" + expired +
                ", email='" + email + '\'' +
                '}';
    }
}
