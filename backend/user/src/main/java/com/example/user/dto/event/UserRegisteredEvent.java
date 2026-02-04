package com.example.user.dto.event;

public record UserRegisteredEvent(String userId,
                                   String email,
                                   String verificationToken, String eventId) {
}
