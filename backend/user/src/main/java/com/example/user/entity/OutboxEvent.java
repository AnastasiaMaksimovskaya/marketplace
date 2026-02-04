package com.example.user.entity;

import com.example.user.enums.OutBoxStatusEnum;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "outbox_event")
public class OutboxEvent extends BaseEntity<String> {
    @Id
    private String id;
    private String aggregateId;
    private String type;
    private String payload;
    private Instant createdAt;
    private OutBoxStatusEnum status;

}
