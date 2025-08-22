package com.projects.auth_service.service;

import com.projects.auth_service.dto.TokenRequest;
import com.projects.auth_service.dto.TokenResponse;

public interface TokenService {

    TokenResponse issueToken(TokenRequest request);

}
