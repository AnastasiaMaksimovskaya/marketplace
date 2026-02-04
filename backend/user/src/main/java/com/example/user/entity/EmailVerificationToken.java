package com.example.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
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
    public @Nullable String getId() {
        return token;
    }
}
