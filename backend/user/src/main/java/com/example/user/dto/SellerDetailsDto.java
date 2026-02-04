package com.example.user.dto;

import com.example.user.enums.UserRole;
import lombok.Data;

@Data
public class SellerDetailsDto implements RoleDetailsDto {
    private String shopName;
    private String businessLicenseNumber;
    private double rate;

    @Override
    public UserRole getUserRole() {
        return UserRole.SELLER;
    }
}
