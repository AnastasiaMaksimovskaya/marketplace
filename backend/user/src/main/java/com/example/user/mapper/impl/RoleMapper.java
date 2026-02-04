package com.example.user.mapper.impl;

import com.example.user.dto.BuyerDetailsDto;
import com.example.user.dto.RoleDetailsDto;
import com.example.user.dto.SellerDetailsDto;
import com.example.user.entity.details.BuyerDetails;
import com.example.user.entity.details.RoleDetails;
import com.example.user.entity.details.SellerDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleMapper {

    private final BuyerMapperImpl buyerMapper;
    private final SellerMapperImpl sellerMapper;

    public RoleDetails toEntity(RoleDetailsDto dto) {
        return switch (dto.getUserRole()) {
            case BUYER -> buyerMapper.toEntity((BuyerDetailsDto) dto);
            case SELLER -> sellerMapper.toEntity((SellerDetailsDto) dto);
        };
    }
    public RoleDetailsDto toDto(RoleDetails entity) {
        return switch (entity.getUserRole()) {
            case BUYER -> buyerMapper.toDto((BuyerDetails) entity);
            case SELLER -> sellerMapper.toDto((SellerDetails) entity);
        };
    }
}
