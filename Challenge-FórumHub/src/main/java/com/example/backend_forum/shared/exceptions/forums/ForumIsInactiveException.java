package com.example.backend_forum.shared.exceptions.forums;

public class ForumIsInactiveException extends RuntimeException {
    public ForumIsInactiveException(String message) {
        super(message);
    }
}
