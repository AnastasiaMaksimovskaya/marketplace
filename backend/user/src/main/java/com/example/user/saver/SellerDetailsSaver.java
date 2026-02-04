package com.example.user.saver;

import com.example.user.entity.details.SellerDetails;
import com.example.user.enums.UserRole;
import com.example.user.repo.SellerDetailsRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SellerDetailsSaver implements RoleDetailsSaver<SellerDetails> {

    private final SellerDetailsRepo sellerDetailsRepo;
    @Override
    public UserRole supports() {
        return UserRole.SELLER;
    }

    @Override
    public Mono<SellerDetails> save(SellerDetails details) {
        return sellerDetailsRepo.save(details);
    }

}
