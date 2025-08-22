package com.projects.auth_service.service;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.projects.auth_service.config.AuthProperties;
import com.projects.auth_service.enums.ErrorType;
import com.projects.auth_service.exception.TokenServiceException;
import com.projects.auth_service.helper.JwtUtil;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtSignerHs256 implements JwtSigner {

    private final AuthProperties authProperties;

    @Override
    public String sign(String subject, String audience, int ttlSeconds, Map<String, Object> customClaims) {
        byte[] key = JwtUtil.decodeKey(authProperties.getSigningSecret());
        if (key.length < 32) {
            throw new ValidationException("auth.signing-secret must be >= 32 bytes");
        }

        try {
            Instant now = Instant.now();
            JWTClaimsSet.Builder b = new JWTClaimsSet.Builder()
                    .issuer(authProperties.getIssuer())
                    .audience(audience)
                    .subject(subject)
                    .issueTime(Date.from(now))
                    .expirationTime(Date.from(now.plusSeconds(ttlSeconds)))
                    .jwtID(UUID.randomUUID().toString());
            if (customClaims != null) {
                for (Map.Entry<String, Object> e : customClaims.entrySet()) {
                    b.claim(e.getKey(), e.getValue());
                }
            }
            SignedJWT jwt = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), b.build());
            jwt.sign(new MACSigner(key));
            return jwt.serialize();
        } catch (Exception e) {
            throw new TokenServiceException(ErrorType.JWT_SIGNING_FAILED);
        }
    }

}
