package com.example.user.entity.details;

import com.example.user.entity.BaseEntity;
import com.example.user.enums.UserRole;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

public abstract class RoleDetails extends BaseEntity<String> {
    @Id
    @Column("user_id")
    protected String userId;

    @Column("user_role")
    protected UserRole role;

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public UserRole getUserRole() {
        return role;
    }
}
