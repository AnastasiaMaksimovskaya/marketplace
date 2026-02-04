package com.example.email_notification.repo;

import com.example.email_notification.entity.SentEmails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SentEmailsRepo extends JpaRepository<SentEmails,String> {
}
