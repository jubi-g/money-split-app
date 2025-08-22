package com.projects.auth_service.exception;

import com.projects.auth_service.enums.ErrorType;
import lombok.Getter;

@Getter
public class TokenServiceException extends RuntimeException {

    private final ErrorType type;

    public TokenServiceException(ErrorType type) {
        super(type.getMessage());
        this.type = type;
    }

}
