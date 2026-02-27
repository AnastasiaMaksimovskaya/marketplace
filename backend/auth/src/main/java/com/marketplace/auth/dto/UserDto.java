package com.marketplace.auth.dto;

import lombok.Data;

@Data
public class UserDto {
    private String id;
    private String email;
    private String password;
    private String role;
    private Boolean isEmailVerified;
    private String status;
}
