package com.example.email_notification.service;

import com.example.email_notification.event.UserRegisteredEvent;
import com.example.email_notification.repo.SentEmailsRepo;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailSenderService {

    private final JavaMailSender mailSender;
    private final EmailTemplateService emailTemplateService;

    @Value("${spring.mail.username}")
    private String fromEmail;


    public EmailSenderService(JavaMailSender mailSender, SentEmailsRepo sentEmailsRepo, EmailTemplateService emailTemplateService) {
        this.mailSender = mailSender;
        this.emailTemplateService = emailTemplateService;
    }

    public void sendVerificationEmail(UserRegisteredEvent userRegisteredEvent) {

        String link = "https://localhost:8080/auth/verify?token=" + userRegisteredEvent.verificationToken();

        MimeMessage message = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED, "UTF-8");
            helper.setFrom(fromEmail);
            helper.setTo(userRegisteredEvent.email());
            helper.setSubject("Confirm your email");
            String html = emailTemplateService.buildEmailVerificationTemplate(link);
            helper.setText(html, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            return;
        }
    }
}

