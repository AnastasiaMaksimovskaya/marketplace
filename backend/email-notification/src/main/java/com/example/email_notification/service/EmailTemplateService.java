package com.example.email_notification.service;

import org.springframework.stereotype.Service;
import org.thymeleaf.spring6.SpringTemplateEngine;

import org.thymeleaf.context.Context;

@Service
public class EmailTemplateService {
    private final SpringTemplateEngine templateEngine;

    public EmailTemplateService(SpringTemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public String buildEmailVerificationTemplate(String verificationLink) {
        Context context = new Context();
        context.setVariable("verificationLink", verificationLink);

        return templateEngine.process(
                "email-verification",
                context
        );
    }
}
