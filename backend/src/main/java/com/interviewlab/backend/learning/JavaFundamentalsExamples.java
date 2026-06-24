package com.interviewlab.backend.learning;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class JavaFundamentalsExamples {
    public static final String COURSE_NAME = "Java Interview Lab";

    public List<String> streamExample(List<String> names) {
        return names.stream()
                .filter(name -> name.length() > 3)
                .map(String::toUpperCase)
                .toList();
    }

    public Optional<String> optionalExample(String value) {
        return Optional.ofNullable(value).filter(text -> !text.isBlank());
    }

    public CompletableFuture<String> completableFutureExample() {
        return CompletableFuture.supplyAsync(() -> "done in another thread");
    }

    public <T> T firstOrThrow(List<T> items) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("List cannot be empty");
        }
        return items.getFirst();
    }

    public String overload(String text) {
        return text;
    }

    public String overload(String text, int times) {
        return text.repeat(times);
    }
}
