package com.projects.auth_service.service;

import com.projects.auth_service.config.AuthProperties;
import com.projects.auth_service.dto.TokenRequest;
import com.projects.auth_service.dto.TokenResponse;
import com.projects.auth_service.entity.OauthClient;
import com.projects.auth_service.enums.ClientStatus;
import com.projects.auth_service.enums.ErrorType;
import com.projects.auth_service.exception.TokenServiceException;
import com.projects.auth_service.repository.OauthClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private final AuthProperties authProperties;
    private final JwtSigner jwtSigner;
    private final OauthClientRepository clientRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public TokenResponse issueToken(TokenRequest request) {
        OauthClient client = clientRepository
                .findByClientId(request.getClientId())
                .orElseThrow(() -> new TokenServiceException(ErrorType.INVALID_CLIENT));

        if (client.getStatus() != ClientStatus.ACTIVE) {
            throw new TokenServiceException(ErrorType.DISABLED_CLIENT);
        }

        if (!passwordEncoder.matches(request.getClientSecret(), client.getClientSecretHash())) {
            throw new TokenServiceException(ErrorType.INVALID_CLIENT);
        }

        String subject = "service:" + client.getClientId();
        String scopeClaim = String.join(" ", client.getAllowedScopes());
        String jwt = jwtSigner.sign(
                subject,
                client.getClientId(),
                authProperties.getTokenTtlSeconds(),
                Map.of("scope", scopeClaim));
        clientRepository.touchLastUsed(client.getId());
        return TokenResponse.of(jwt, authProperties.getTokenTtlSeconds(), client.getAllowedScopesList());
    }

}
