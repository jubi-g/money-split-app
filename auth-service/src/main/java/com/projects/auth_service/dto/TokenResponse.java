package com.projects.auth_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenResponse {

    String accessToken;
    String tokenType;
    Integer expiresIn;
    Set<String> scopes;

    public static TokenResponse of(String jwt, int ttlSeconds, Set<String> scopes) {
        return TokenResponse.builder()
                .accessToken(jwt)
                .tokenType("Bearer")
                .expiresIn(ttlSeconds)
                .scopes(scopes)
                .build();
    }
}
