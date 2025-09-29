package com.example.library.security.dto;

public record AuthenticationResponse(
        String token,
        long expiresIn
) {
}
