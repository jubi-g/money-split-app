package com.projects.auth_service.exception.handlers;

import com.projects.auth_service.dto.ApiResponse;
import com.projects.auth_service.dto.ErrorResponse;
import com.projects.auth_service.enums.ErrorType;
import com.projects.auth_service.exception.TokenServiceException;
import com.projects.auth_service.helper.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class DomainExceptionHandler {

    @ExceptionHandler(TokenServiceException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleTokenService(TokenServiceException ex) {
        return ResponseUtil.error(ex.getType(), ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleGeneric(Exception ex, HttpServletRequest req) {
        log.error("Encountered unhandled exception: ", ex);
        return ResponseUtil.error(ErrorType.GENERIC_ERROR, "Request could not be processed");
    }

}
