package com.projects.auth_service.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "auth")
public class AuthProperties {

    @NotBlank
    private String signingSecret;

    @NotBlank
    private String issuer = "auth-service";

    @Min(300)
    private int tokenTtlSeconds = 900;

}
