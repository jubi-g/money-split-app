package com.projects.auth_service.entity;

import com.projects.auth_service.enums.ClientStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(exclude = "clientSecretHash")
@Table(
        name = "oauth_client",
        uniqueConstraints = @UniqueConstraint(name = "unq_client_id", columnNames = "client_id")
)
public class OauthClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_id", nullable = false, length = 100)
    private String clientId;

    @Column(name = "client_secret_hash", nullable = false, length = 100)
    private String clientSecretHash;

    @Column(name = "allowed_scopes", nullable = false, columnDefinition = "TEXT")
    private String allowedScopes;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 16)
    private ClientStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "last_used_at")
    private Instant lastUsedAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) createdAt = Instant.now();
    }

    public Set<String> getAllowedScopesList() {
        if (allowedScopes == null || allowedScopes.isBlank()) {
            return new HashSet<>();
        }
        return Arrays.stream(allowedScopes.split("[,\\s]+"))
                .filter(s -> !s.isBlank())
                .collect(Collectors.toCollection(HashSet::new));
    }

}
