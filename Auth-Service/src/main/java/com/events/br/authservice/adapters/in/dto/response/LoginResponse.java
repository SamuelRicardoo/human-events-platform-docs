package com.events.br.authservice.adapters.in.dto.response;

public record LoginResponse(String accessToken, String tokenType) {

    public LoginResponse {
        if (accessToken == null || accessToken.isBlank()) {
            throw new IllegalArgumentException("Access token is required");
        }

        if (tokenType == null || tokenType.isBlank()) {
            throw new IllegalArgumentException("Token type is required");
        }
    }
}
