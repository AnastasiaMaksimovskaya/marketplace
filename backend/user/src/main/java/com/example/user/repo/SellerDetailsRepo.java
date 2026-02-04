package com.example.user.repo;

import com.example.user.entity.details.SellerDetails;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface SellerDetailsRepo extends ReactiveCrudRepository<SellerDetails, String> {
}
