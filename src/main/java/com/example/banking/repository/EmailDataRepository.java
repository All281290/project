package com.example.banking.repository;

import com.example.banking.entity.EmailData;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailDataRepository extends JpaRepository<EmailData, Long> {

    boolean existsByEmailIgnoreCase(String email);

    Optional<EmailData> findByIdAndUserId(Long id, Long userId);

    long countByUserId(Long userId);
}
