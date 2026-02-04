package com.example.user.saver;

import com.example.user.entity.details.BuyerDetails;
import com.example.user.enums.UserRole;
import com.example.user.repo.BuyerDetailsRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BuyerDetailsSaver implements RoleDetailsSaver<BuyerDetails> {

    private final BuyerDetailsRepo buyerDetailsRepo;

    @Override
    public UserRole supports() {
        return UserRole.BUYER;
    }

    @Override
    public Mono<BuyerDetails> save(BuyerDetails details) {
        return buyerDetailsRepo.save(details);
    }
}
