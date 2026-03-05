package com.example.backend_forum.forums.dto;

import com.example.backend_forum.shared.utils.enums.ForumType;

import java.util.UUID;

public record ReadForumDetailDTO(
        UUID id,
        String name,
        String description,
        ForumType type,
        UUID createdById,
        boolean active
) {}