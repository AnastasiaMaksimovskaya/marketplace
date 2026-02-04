package com.example.user.dto;

import com.example.user.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "userRole",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = BuyerDetailsDto.class, name = "BUYER"),
        @JsonSubTypes.Type(value = SellerDetailsDto.class, name = "SELLER")
})
public interface RoleDetailsDto {
    UserRole getUserRole();
}
