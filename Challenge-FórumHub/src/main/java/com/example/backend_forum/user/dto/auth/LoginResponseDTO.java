package com.example.backend_forum.user.dto.auth;

import com.example.backend_forum.user.dto.user.UserResponseDTO;

public record LoginResponseDTO (
        String accessToken,
        UserResponseDTO user
) {}
