package com.example.demo.user.infrastructure.in.rest.dto;

public record RegisterRequest(
        String username, String rawPassword, String confirmRawPassword, String email
) {
}
