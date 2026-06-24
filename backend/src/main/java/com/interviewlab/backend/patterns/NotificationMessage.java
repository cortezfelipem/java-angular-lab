package com.interviewlab.backend.patterns;

public class NotificationMessage {
    private final String title;
    private final String body;
    private final String destination;

    private NotificationMessage(Builder builder) {
        this.title = builder.title;
        this.body = builder.body;
        this.destination = builder.destination;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String title() {
        return title;
    }

    public String body() {
        return body;
    }

    public String destination() {
        return destination;
    }

    public static class Builder {
        private String title;
        private String body;
        private String destination;

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        public NotificationMessage build() {
            return new NotificationMessage(this);
        }
    }
}
