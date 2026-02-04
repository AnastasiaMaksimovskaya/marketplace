package com.example.user.mapper.impl;

import com.example.user.dto.SellerDetailsDto;
import com.example.user.entity.details.SellerDetails;
import com.example.user.mapper.SellerMapper;
import org.springframework.stereotype.Component;

@Component
public class SellerMapperImpl implements SellerMapper {
    @Override
    public SellerDetails toEntity(SellerDetailsDto sellerDetailsDto) {
        if (sellerDetailsDto == null) {
            return null;
        }
        SellerDetails sellerDetails = new SellerDetails();
        sellerDetails.setShopName(sellerDetailsDto.getShopName());
        return sellerDetails;
    }

    @Override
    public SellerDetailsDto toDto(SellerDetails sellerDetails) {
        if (sellerDetails == null) {
            return null;
        }
        SellerDetailsDto sellerDetailsDto = new SellerDetailsDto();
        sellerDetailsDto.setShopName(sellerDetails.getShopName());
        sellerDetailsDto.setRate(sellerDetails.getRate());
        return null;
    }
}
