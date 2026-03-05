package com.example.backend_forum.shared.exceptions.topics;

public class ClosedTopicException extends RuntimeException {
    public ClosedTopicException(String message) {
        super(message);
    }
}
