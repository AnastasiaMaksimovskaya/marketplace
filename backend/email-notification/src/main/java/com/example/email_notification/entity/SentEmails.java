package com.example.email_notification.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table (name = "sent_emails")
public class SentEmails {
    @Id
    private String id;
    private String userId;
    private String email;
    private Instant sentAt;
    private String type;
    private String status;

    public SentEmails(String id, String userId, String email, Instant sentAt, String type, String status) {
        this.id = id;
        this.userId = userId;
        this.email = email;
        this.sentAt = sentAt;
        this.type = type;
        this.status = status;
    }

    public SentEmails() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Instant getSentAt() {
        return sentAt;
    }

    public void setSentAt(Instant sentAt) {
        this.sentAt = sentAt;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
