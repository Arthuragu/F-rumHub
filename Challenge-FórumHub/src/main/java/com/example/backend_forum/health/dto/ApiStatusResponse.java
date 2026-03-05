package com.example.backend_forum.health.dto;

import java.time.LocalDateTime;

public record ApiStatusResponse(
        String status,
        String message,
        LocalDateTime timestamp
) {}
