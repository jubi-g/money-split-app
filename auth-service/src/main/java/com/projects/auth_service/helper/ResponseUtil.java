package com.projects.auth_service.helper;

import com.projects.auth_service.dto.ApiResponse;
import com.projects.auth_service.dto.ErrorResponse;
import com.projects.auth_service.enums.ErrorType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public final class ResponseUtil {
    private ResponseUtil() {}

    public static ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(T body) {
        return ResponseEntity.ok(new ApiResponse<>(body, null));
    }

    public static <T> ResponseEntity<ApiResponse<T>> created(T body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(body, null));
    }

    public static <T> ResponseEntity<ApiResponse<T>> withStatus(T body, HttpStatus status) {
        return ResponseEntity.status(status).body(new ApiResponse<>(body, null));
    }

    public static ResponseEntity<ApiResponse<ErrorResponse>> error(ErrorResponse err, HttpStatus status) {
        return ResponseEntity.status(status).body(new ApiResponse<>(err, null));
    }

    public static ResponseEntity<ApiResponse<ErrorResponse>> error(ErrorType errorType, String description) {
        String errDescription = description != null ? description : errorType.getMessage();
        ErrorResponse errBody = ErrorResponse.builder().code(errorType.getCode()).description(errDescription).build();
        return ResponseEntity.status(errorType.getHttpStatus()).body(new ApiResponse<>(errBody, null));
    }

}
