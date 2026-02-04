package com.example.user.dto;

import com.example.user.enums.UserRole;
import lombok.Data;

@Data
public class BuyerDetailsDto implements RoleDetailsDto {
    @Override
    public UserRole getUserRole() {
        return UserRole.BUYER;
    }

    private String businessLicenseNumber;
}
