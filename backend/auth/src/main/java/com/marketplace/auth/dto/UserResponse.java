package com.marketplace.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private String id;
    private String email;
    private String role;
    private Boolean isEmailVerified;
    private String status;
}
