package com.example.user.mapper.impl;

import com.example.user.dto.BuyerDetailsDto;
import com.example.user.entity.details.BuyerDetails;
import com.example.user.mapper.BuyerMapper;
import org.springframework.stereotype.Component;

@Component
public class BuyerMapperImpl implements BuyerMapper {
    @Override
    public BuyerDetails toEntity(BuyerDetailsDto buyerDetailsDto) {
        if (buyerDetailsDto == null) {
            return null;
        }
        BuyerDetails buyerDetails = new BuyerDetails();
        buyerDetails.setLoyaltyCardNumber(buyerDetails.getLoyaltyCardNumber());
        return buyerDetails;
    }

    @Override
    public BuyerDetailsDto toDto(BuyerDetails buyerDetails) {
        return null;
    }
}
