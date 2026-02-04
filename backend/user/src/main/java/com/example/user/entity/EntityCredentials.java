package com.example.user.entity;

import com.example.user.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.*;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("users_credential")
public class EntityCredentials extends BaseEntity<String> {
    @Id
    private String userId;
    private String email;
    private String password;
    private String role;
    private Boolean isEmailVerified;
    private StatusEnum status;
    private String provider;
    @Transient
    private boolean isNew = true;
    @CreatedDate
    @Column("created_at")
    protected Instant createdAt;

    @LastModifiedDate
    @Column("updated_at")
    protected Instant updatedAt;

    @Override
    public boolean isNew() {
        return createdAt == null;
    }

    @Override
    public @Nullable String getId() {
        return userId;
    }
}
