package com.example.user.service;

import com.example.user.dto.RoleDetailsDto;
import com.example.user.dto.UserRequestDto;
import com.example.user.dto.UserResponseDto;
import com.example.user.dto.event.UserRegisteredEvent;
import com.example.user.entity.*;
import com.example.user.entity.details.RoleDetails;
import com.example.user.enums.StatusEnum;
import com.example.user.enums.TopicEnum;
import com.example.user.exception.InfoException;
import com.example.user.mapper.ProfileMapper;
import com.example.user.mapper.UserCredentialMapper;
import com.example.user.mapper.impl.OutboxEventMapper;
import com.example.user.mapper.impl.RoleMapper;
import com.example.user.repo.EmailVerificationTokenRepo;
import com.example.user.repo.OutboxEventRepo;
import com.example.user.repo.ProfileRepo;
import com.example.user.repo.UserCredentialRepo;
import com.example.user.saver.RoleSaverRegistry;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuples;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserCredentialRepo userCredentialRepo;
    private final EmailVerificationTokenRepo emailVerificationTokenRepo;
    private final ProfileRepo profileRepo;
    private final UserCredentialMapper userCredentialMapper;
    private final RoleMapper roleMapper;
    private final ProfileMapper profileMapper;
    private final RoleSaverRegistry roleSaverRegistry;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final OutboxEventMapper outboxEventMapper;
    private final OutboxEventRepo outboxEventRepo;

    public Mono<EntityCredentials> findByEmail(String email) {
        return userCredentialRepo.findByEmail(email);
    }

    @Transactional
    public Mono<UserResponseDto> saveUser(UserRequestDto userRequestDto) {
        return userCredentialRepo.findByEmail(userRequestDto.getEmail()).flatMap(entityCredentials -> {
            if (entityCredentials.getIsEmailVerified()) {
                return Mono.error(new InfoException("user already exists"));
            } else if (entityCredentials.getStatus().equals(StatusEnum.BLOCKED)) {
                return Mono.error(new InfoException("user was blocked"));
            }
            return emailVerificationTokenRepo.existsActiveTokenByUserId(entityCredentials.getUserId())
                    .flatMap(hasActive -> {
                        if (hasActive) {
                            return Mono.error(new InfoException("email already exists"));
                        } else {
                            return Mono.<UserResponseDto>empty();
                        }
                    });
        }).switchIfEmpty(Mono.defer(() -> {
            EntityCredentials userCredentials = userCredentialMapper.toEntity(userRequestDto);
            Profile profile = profileMapper.toEntity(userRequestDto);
            String id = UUID.randomUUID().toString();
            userCredentials.setUserId(id);
            userCredentials.setIsEmailVerified(false);
            userCredentials.setStatus(StatusEnum.NON_VERIFIED);
            return userCredentialRepo.save(userCredentials).onErrorMap(ex -> {
                        if (ex instanceof org.springframework.dao.DuplicateKeyException ||
                                (ex.getMessage() != null && ex.getMessage().contains("uq_user_email"))) {
                            return new InfoException("email already exists");
                        }
                        return ex;
                    }).flatMap(credentials -> {
                        profile.setUserId(credentials.getUserId());
                        profile.setNew(true);
                        return profileRepo.save(profile).doOnSuccess(BaseEntity::markNotNew);
                    }).flatMap(savedProfile -> {
                        RoleDetailsDto roleDetailsDto = userRequestDto.getRoleDetailsDto();
                        RoleDetails roleDetails = roleMapper.toEntity(roleDetailsDto);
                        roleDetails.setUserId(savedProfile.getUserId());
                        roleDetails.setNew(true);
                        return roleSaverRegistry.save(roleDetails)
                                .map(savedDetails -> Tuples.of(savedProfile, savedDetails));
                    }).flatMap(tuple -> {
                                return generateToken(id).flatMap(token -> {
                                    String eventId = UUID.randomUUID().toString();
                                    UserRegisteredEvent event = new UserRegisteredEvent(id, userCredentials.getEmail(), token, eventId);
                                    OutboxEvent outboxEvent = outboxEventMapper.fromEvent(id, event, TopicEnum.USER_REGISTERED.getName(), eventId);
                                    return outboxEventRepo.save(outboxEvent).doOnSuccess(OutboxEvent::markNotNew);
                                }).thenReturn(tuple);
                            }
                    )
                    .map(tuple -> profileMapper.toDto(tuple.getT1(), tuple.getT2()));
        }));
    }

    private Mono<Boolean> hasActiveVerificationToken(@Email @NotBlank String email) {
        return userCredentialRepo.findByEmail(email).flatMap(entityCredentials -> {
            return emailVerificationTokenRepo.existsActiveTokenByUserId(entityCredentials.getUserId()).defaultIfEmpty(false);
        });
    }

    private Mono<String> generateToken(String userId) {
        String verificationToken = UUID.randomUUID().toString();
        EmailVerificationToken emailVerificationToken = new EmailVerificationToken();
        emailVerificationToken.setUserId(userId);
        emailVerificationToken.setToken(verificationToken);
        emailVerificationToken.setCreatedAt(Instant.now());
        emailVerificationToken.setExpiresAt(Instant.now().plus(Duration.ofHours(24)));
        return emailVerificationTokenRepo.save(emailVerificationToken).doOnSuccess(EmailVerificationToken::markNotNew).map(EmailVerificationToken::getToken);
    }

    public Mono<Void> verifyByToken(String token) {
        Mono<EmailVerificationToken> emailVerificationToken = emailVerificationTokenRepo.findById(token);
        return emailVerificationToken.flatMap(emailVerificationToken1 -> {
            if (emailVerificationToken1 == null) {
                return Mono.error(new InfoException("email verification token is wrong"));
            }
            String userId = emailVerificationToken1.getUserId();
            return userCredentialRepo.findById(userId).flatMap(entityCredentials -> {
                if (entityCredentials.getIsEmailVerified()) {
                    return Mono.error(new InfoException("email already verified"));
                }
                entityCredentials.setIsEmailVerified(true);
                entityCredentials.setStatus(StatusEnum.ACTIVE);
                return userCredentialRepo.save(entityCredentials).then();
            });
        });
    }
}
