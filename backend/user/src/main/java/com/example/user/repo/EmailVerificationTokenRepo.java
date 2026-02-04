package com.example.user.repo;

import com.example.user.entity.EmailVerificationToken;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface EmailVerificationTokenRepo extends ReactiveCrudRepository<EmailVerificationToken, String> {

    @Query("SELECT EXISTS( SELECT 1 FROM email_verification_tokens WHERE user_id=:userId AND used_at IS NULL AND expires_at>now()) AS exists")
    Mono<Boolean> existsActiveTokenByUserId(String userId);

}
