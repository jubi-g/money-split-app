package com.projects.auth_service.repository;

import com.projects.auth_service.entity.OauthClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface OauthClientRepository extends JpaRepository<OauthClient, Long> {

    Optional<OauthClient> findByClientId(String clientId);

    @Modifying(clearAutomatically = true)
    @Transactional(propagation = Propagation.MANDATORY)
    @Query("""
        UPDATE OauthClient c
        SET c.lastUsedAt = CURRENT_TIMESTAMP
        WHERE c.id = :id
    """)
    int touchLastUsed(Long id);

}
