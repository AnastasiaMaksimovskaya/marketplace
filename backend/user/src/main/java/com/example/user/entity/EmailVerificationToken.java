package com.example.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "email_verification_tokens")
public class EmailVerificationToken extends BaseEntity<String> {

    @Id
    private String token;

    private String userId;

    private Instant expiresAt;

    private Instant createdAt;

    @Override
    public String getId() {
        return token;
    }
}
