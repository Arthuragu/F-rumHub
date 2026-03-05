package com.example.backend_forum.user.dto.user;

import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String name,
        String email,
        String role
) {}