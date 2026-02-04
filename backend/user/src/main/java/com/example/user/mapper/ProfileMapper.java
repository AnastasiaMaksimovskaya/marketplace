package com.example.user.mapper;

import com.example.user.dto.UserRequestDto;
import com.example.user.dto.UserResponseDto;
import com.example.user.entity.details.BuyerDetails;
import com.example.user.entity.Profile;
import com.example.user.entity.details.RoleDetails;
import com.example.user.entity.details.SellerDetails;

import java.util.List;

public interface ProfileMapper {
    Profile toEntity(UserRequestDto userRequestDto);

    UserResponseDto toDto(Profile profile, RoleDetails roleDetails);
}
