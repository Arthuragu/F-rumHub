package com.example.backend_forum.shared.exceptions.topics;

public class TopicNotFoundException extends RuntimeException {
    public TopicNotFoundException(String message) {
        super(message);
    }
}
