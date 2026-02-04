package com.example.user.dto;

import com.example.user.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class UserRequestDto {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;
    @NotBlank
    private String middleName;

    private UserRole role;

    private RoleDetailsDto roleDetailsDto;

}
