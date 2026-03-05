package com.example.backend_forum.forums.dto;

import com.example.backend_forum.shared.utils.enums.ForumType;

import java.util.UUID;

public record ReadForumListDTO(
        UUID id,
        String name,
        ForumType type
) {}