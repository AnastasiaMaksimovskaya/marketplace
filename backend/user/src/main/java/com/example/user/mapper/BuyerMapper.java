package com.example.user.mapper;

import com.example.user.dto.BuyerDetailsDto;
import com.example.user.entity.details.BuyerDetails;

public interface BuyerMapper {
    BuyerDetails toEntity(BuyerDetailsDto userRequestDto);

    BuyerDetailsDto toDto(BuyerDetails buyerDetails);
}
