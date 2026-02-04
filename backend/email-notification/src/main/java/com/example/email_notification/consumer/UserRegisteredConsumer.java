package com.example.email_notification.consumer;

import com.example.email_notification.entity.SentEmails;
import com.example.email_notification.enums.SmsStatus;
import com.example.email_notification.enums.SmsType;
import com.example.email_notification.event.UserRegisteredEvent;
import com.example.email_notification.repo.SentEmailsRepo;
import com.example.email_notification.service.EmailSenderService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@Slf4j
public class UserRegisteredConsumer {
    private final EmailSenderService emailSenderService;
    private final SentEmailsRepo sentEmailsRepo;
    private final ObjectMapper objectMapper;


    public UserRegisteredConsumer(EmailSenderService emailSenderService, SentEmailsRepo sentEmailsRepo, ObjectMapper objectMapper) {
        this.emailSenderService = emailSenderService;
        this.sentEmailsRepo = sentEmailsRepo;
        this.objectMapper = objectMapper;
    }


    @KafkaListener(
            topics = "user-registered",
            groupId = "email-notification-group"
    )
    public void sendEmail(String payload) {
        try {
            UserRegisteredEvent userRegisteredEvent;
            try {
                userRegisteredEvent = objectMapper.readValue(payload, UserRegisteredEvent.class);
            } catch (JsonProcessingException e) {
                log.error("Failed to deserialize Kafka message: {}", payload, e);
                return;
            }
            MDC.put("eventId", userRegisteredEvent.eventId());
            MDC.put("userId", userRegisteredEvent.userId());
            MDC.put("email", userRegisteredEvent.email());
            try {
                log.info("Received event: {}", userRegisteredEvent);
                SentEmails sentEmail = new SentEmails(
                        userRegisteredEvent.eventId(),
                        userRegisteredEvent.userId(),
                        userRegisteredEvent.email(),
                        Instant.now(),
                        SmsType.EMAIL_VERIFICATION.toString(),
                        SmsStatus.SENT.toString()
                );
                sentEmailsRepo.save(sentEmail);
            } catch (DataIntegrityViolationException e) {
                return;
            } finally {
                MDC.clear();
            }
            emailSenderService.sendVerificationEmail(userRegisteredEvent);
        } catch (
                Exception e) {
            log.error("Failed to process Kafka message: {}", payload, e);
        }
    }
}
