package com.example.user.mapper.impl;

import com.example.user.dto.RoleDetailsDto;
import com.example.user.dto.UserRequestDto;
import com.example.user.dto.UserResponseDto;
import com.example.user.entity.details.BuyerDetails;
import com.example.user.entity.Profile;
import com.example.user.entity.details.RoleDetails;
import com.example.user.entity.details.SellerDetails;
import com.example.user.mapper.ProfileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProfileMapperImpl implements ProfileMapper {

    private final RoleMapper roleMapper;

    @Override
    public Profile toEntity(UserRequestDto userRequestDto) {
        if (userRequestDto == null) {
            return null;
        }
        Profile profile = new Profile();
        profile.setEmail(userRequestDto.getEmail());
        profile.setFirstName(userRequestDto.getFirstName());
        profile.setLastName(userRequestDto.getLastName());
        profile.setMiddleName(userRequestDto.getMiddleName());
        profile.setRole(userRequestDto.getRole());
        return profile;
    }

    @Override
    public UserResponseDto toDto(Profile profile, RoleDetails roleDetails) {
        if (profile == null) {
            return null;
        }
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setEmail(profile.getEmail());
        userResponseDto.setRole(profile.getRole().toString());
        RoleDetailsDto dto = roleMapper.toDto(roleDetails);
        userResponseDto.setRoleDetailsDto(dto);
        return userResponseDto;
    }
}
