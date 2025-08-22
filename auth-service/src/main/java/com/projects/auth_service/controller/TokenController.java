package com.projects.auth_service.controller;

import com.projects.auth_service.dto.ApiResponse;
import com.projects.auth_service.dto.TokenRequest;
import com.projects.auth_service.dto.TokenResponse;
import com.projects.auth_service.helper.ResponseUtil;
import com.projects.auth_service.service.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/token")
@RequiredArgsConstructor
public class TokenController {

    private final TokenService tokenService;

    @PostMapping()
    public ResponseEntity<ApiResponse<TokenResponse>> issueToken(@Valid @RequestBody TokenRequest request) {
        return ResponseUtil.created(tokenService.issueToken(request));
    }

}
