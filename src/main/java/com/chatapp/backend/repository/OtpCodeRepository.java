package com.chatapp.backend.repository;

import com.chatapp.backend.entity.OtpCode;
import com.chatapp.backend.entity.enums.OtpType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OtpCodeRepository extends JpaRepository<OtpCode, UUID> {

    Optional<OtpCode> findByEmailAndCodeAndOtpTypeAndUsedFalse(
            String email,
            String code,
            OtpType type
    );

    void deleteAllByEmailAndOtpType(String email, OtpType type);
}
