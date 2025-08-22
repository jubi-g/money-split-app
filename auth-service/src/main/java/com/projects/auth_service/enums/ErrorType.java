package com.projects.auth_service.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.Arrays;
import java.util.Optional;

@Getter
public enum ErrorType {
    GENERIC_ERROR       ("internal_server_error", "Internal server error", HttpStatus.INTERNAL_SERVER_ERROR),
    JWT_SIGNING_FAILED  ("jwt_sign_error", "Failed to sign token", HttpStatus.SERVICE_UNAVAILABLE),
    INVALID_REQUEST     ("invalid_request", "Invalid request", HttpStatus.BAD_REQUEST),
    INVALID_TOKEN       ("invalid_token", "Missing or malformed parameters", HttpStatus.BAD_REQUEST),
    INVALID_CLIENT      ("invalid_client", "Client authentication failed", HttpStatus.UNAUTHORIZED),
    DISABLED_CLIENT     ("disabled_client", "Client is disabled", HttpStatus.UNAUTHORIZED);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorType(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.httpStatus = status;
    }

    public static Optional<ErrorType> fromCode(String code) {
        if (code == null) return Optional.empty();
        return Arrays.stream(values())
                .filter(c -> c.code.equalsIgnoreCase(code.trim()))
                .findFirst();
    }
}
