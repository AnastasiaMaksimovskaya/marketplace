package com.example.user.mapper.impl;

import com.example.user.entity.OutboxEvent;
import com.example.user.enums.OutBoxStatusEnum;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OutboxEventMapper {

    private final ObjectMapper objectMapper;

    public OutboxEvent fromEvent (String userId, Object event, String type, String id) {
        try {
            OutboxEvent outboxEvent = new OutboxEvent();
            outboxEvent.setId(id);
            outboxEvent.setAggregateId(userId);
            outboxEvent.setType(type);
            outboxEvent.setPayload(objectMapper.writeValueAsString(event));
            outboxEvent.setStatus(OutBoxStatusEnum.NEW);
            outboxEvent.setCreatedAt(Instant.now());
            return outboxEvent;
        } catch (JacksonException e) {
            throw new IllegalStateException("Failed to serialize outbox event", e);
        }
    }
}
