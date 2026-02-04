package com.example.user.repo;

import com.example.user.entity.EntityCredentials;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UserCredentialRepo extends ReactiveCrudRepository<EntityCredentials, String> {
    Mono<EntityCredentials> findByEmail(String email);
}
