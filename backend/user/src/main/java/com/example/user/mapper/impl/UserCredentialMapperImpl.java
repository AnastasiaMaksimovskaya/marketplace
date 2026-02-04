package com.example.user.mapper.impl;

import com.example.user.dto.UserRequestDto;
import com.example.user.entity.EntityCredentials;
import com.example.user.mapper.UserCredentialMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserCredentialMapperImpl implements UserCredentialMapper {
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public EntityCredentials toEntity(UserRequestDto userRequestDto) {
        EntityCredentials userCredentials = new EntityCredentials();
        userCredentials.setEmail(userRequestDto.getEmail());
        userCredentials.setRole(userRequestDto.getRole().toString());
        userCredentials.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        return userCredentials;
    }
}
