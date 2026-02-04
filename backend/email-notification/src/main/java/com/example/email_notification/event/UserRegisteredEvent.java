package com.example.email_notification.event;

public record UserRegisteredEvent(String email, String verificationToken, String userId, String eventId) {

}
