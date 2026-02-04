package com.example.user.entity;

import com.example.user.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "profile")
public class Profile extends BaseEntity<String> {

    @Id
    @Column("user_id")
    private String userId;

    @Column("first_name")
    private String firstName;

    @Column("middle_name")
    private String middleName;

    @Column("last_name")
    private String lastName;

    @Column("email")
    private String email;
    @Column("user_role")
    private UserRole role;

    @Override
    public @Nullable String getId() {
        return userId;
    }
}
