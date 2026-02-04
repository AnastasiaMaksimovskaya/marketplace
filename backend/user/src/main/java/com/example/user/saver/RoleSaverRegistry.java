package com.example.user.saver;

import com.example.user.entity.details.RoleDetails;
import com.example.user.enums.UserRole;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class RoleSaverRegistry {
    private final Map<UserRole, RoleDetailsSaver<?>> savers;

    public RoleSaverRegistry(List<RoleDetailsSaver<?>> savers) {
        this.savers = savers.stream().collect(Collectors.toMap(RoleDetailsSaver::supports, Function.identity()));
    }

    @SuppressWarnings("unchecked")
    public <T extends RoleDetails> Mono<T> save(T details) {
        return ((RoleDetailsSaver<T>) savers.get(details.getUserRole())).save(details);
    }
}
