package com.example.user.saver;

import com.example.user.entity.details.RoleDetails;
import com.example.user.enums.UserRole;
import reactor.core.publisher.Mono;

public interface RoleDetailsSaver <T extends RoleDetails> {
    UserRole supports();
    Mono<T> save(T details);
}
