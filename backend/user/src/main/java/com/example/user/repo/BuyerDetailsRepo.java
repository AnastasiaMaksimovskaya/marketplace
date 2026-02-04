package com.example.user.repo;

import com.example.user.entity.details.BuyerDetails;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface BuyerDetailsRepo extends ReactiveCrudRepository<BuyerDetails, String> {
}
