package com.example.user.mapper;

import com.example.user.dto.SellerDetailsDto;
import com.example.user.entity.details.SellerDetails;

public interface SellerMapper {
    SellerDetails toEntity(SellerDetailsDto userRequestDto);

    SellerDetailsDto toDto(SellerDetails sellerDetails);
}
