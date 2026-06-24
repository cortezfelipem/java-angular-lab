package com.interviewlab.backend.learning;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailNotificationService extends AbstractNotificationService {
    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);

    @Override
    public void send(String destination, String message) {
        log.info("Sending email to {} with message {}", destination, prefix(message));
    }
}
