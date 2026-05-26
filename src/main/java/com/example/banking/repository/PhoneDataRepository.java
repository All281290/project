package com.example.banking.repository;

import com.example.banking.entity.PhoneData;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneDataRepository extends JpaRepository<PhoneData, Long> {

    boolean existsByPhone(String phone);

    Optional<PhoneData> findByIdAndUserId(Long id, Long userId);

    long countByUserId(Long userId);
}
