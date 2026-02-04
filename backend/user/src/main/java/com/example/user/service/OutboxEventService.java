package com.example.user.service;

import com.example.user.enums.OutBoxStatusEnum;
import com.example.user.repo.OutboxEventRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class OutboxEventService {
    private final OutboxEventRepo outboxEventRepo;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Scheduled(fixedDelay = 3000, initialDelay = 30000)
    public void publishOutbox() {
        outboxEventRepo.findByStatus(OutBoxStatusEnum.NEW)
                .flatMap(event ->
                                Mono.fromFuture(kafkaTemplate.send("user-registered",
                                                event.getAggregateId(),
                                                event.getPayload()))
                                        .then(outboxEventRepo.changeStatus(event.getId(), OutBoxStatusEnum.SENT))
                                        .onErrorResume(e -> outboxEventRepo.changeStatus(event.getId(), OutBoxStatusEnum.FAILED))
                        , 5
                )
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe();
    }


}
