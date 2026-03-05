package com.example.backend_forum.security.config;

import com.example.backend_forum.security.handlers.CustomAccessDeniedHandler;
import com.example.backend_forum.security.handlers.CustomAuthenticationEntryPoint;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityExceptionConfig {

    public SecurityExceptionConfig(
            CustomAuthenticationEntryPoint authenticationEntryPoint,
            CustomAccessDeniedHandler accessDeniedHandler
    ) {
        // apenas garante criação dos beans
    }
}