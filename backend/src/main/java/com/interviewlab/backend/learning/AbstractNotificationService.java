package com.interviewlab.backend.learning;

public abstract class AbstractNotificationService implements NotificationService {
    protected String prefix(String message) {
        return "[Interview Lab] " + message;
    }
}
