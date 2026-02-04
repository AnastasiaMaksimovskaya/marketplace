package com.example.user.repo;

import com.example.user.entity.OutboxEvent;
import com.example.user.enums.OutBoxStatusEnum;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OutboxEventRepo extends ReactiveCrudRepository<OutboxEvent,String> {
    Flux<OutboxEvent> findByStatus(OutBoxStatusEnum outBoxStatusEnum);

    @Query("UPDATE outbox_event SET status  = :status WHERE id = :id")
    Mono<OutboxEvent> changeStatus(String id, OutBoxStatusEnum status);
}
