package com.example.user.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserResponseDto {
    private Long id;
    private String email;
    private String role;
    private RoleDetailsDto roleDetailsDto;
}
