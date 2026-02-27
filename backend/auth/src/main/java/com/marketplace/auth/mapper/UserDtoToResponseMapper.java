package com.marketplace.auth.mapper;

import com.marketplace.auth.dto.UserDto;
import com.marketplace.auth.dto.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserDtoToResponseMapper {
    public UserResponse toResponse(UserDto user) {
        UserResponse r = new UserResponse();
        r.setId(user.getId());
        r.setEmail(user.getEmail());
        r.setRole(user.getRole());
        r.setIsEmailVerified(user.getIsEmailVerified());
        r.setStatus(user.getStatus());
        return r;
    }
}
