package com.myproject.api.repositories;

import com.myproject.api.entities.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findTopByEmailOrderByCreatedAtDesc(String email);

    // find a specific token hash for an email (useful when multiple codes were issued)
    Optional<PasswordResetToken> findFirstByEmailAndTokenHash(String email, String tokenHash);

    // locate a record by resetKey (used when verifying during password reset)
    Optional<PasswordResetToken> findFirstByEmailAndResetKey(String email, String resetKey);

    @Modifying
    @Transactional
    @Query("DELETE FROM PasswordResetToken prt WHERE prt.email = ?1")
    void deleteByEmail(String email);
}
