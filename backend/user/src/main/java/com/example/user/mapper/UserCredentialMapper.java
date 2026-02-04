package com.example.user.mapper;

import com.example.user.dto.UserRequestDto;
import com.example.user.entity.EntityCredentials;

public interface UserCredentialMapper {
    EntityCredentials toEntity(UserRequestDto userRequestDto);
}
