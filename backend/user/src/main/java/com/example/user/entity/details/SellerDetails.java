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
@Table(name = "seller_details")
public class SellerDetails extends RoleDetails {

    @Column("shop_name")
    private String shopName;

    private double rate;

    @Override
    public UserRole getUserRole() {
        return UserRole.SELLER;
    }

    @Override
    public @Nullable String getId() {
        return userId;
    }
}
