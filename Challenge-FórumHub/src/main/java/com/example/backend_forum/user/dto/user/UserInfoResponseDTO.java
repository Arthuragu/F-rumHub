package com.example.backend_forum.user.dto.user;

import com.example.backend_forum.shared.utils.enums.UserRoles;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserInfoResponseDTO(
        UUID id,
        String name,
        String email,
        String phone,
        UserRoles role,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}