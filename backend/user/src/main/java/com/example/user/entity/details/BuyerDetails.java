package com.example.user.entity.details;

import com.example.user.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table (name = "buyer_details")
public class BuyerDetails extends RoleDetails {


    @Column("loyalty_card_number")
    private String loyaltyCardNumber;

    @Override
    public UserRole getUserRole() {
        return UserRole.BUYER;
    }

    @Override
    public @Nullable String getId() {
        return userId;
    }
}
