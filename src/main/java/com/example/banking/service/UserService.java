package com.example.banking.service;

import com.example.banking.dto.UserResponse;
import com.example.banking.repository.UserRepository;
import java.time.LocalDate;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Cacheable(cacheNames = "users", key = "{#dateOfBirth, #phone, #name, #email, #pageable.pageNumber, #pageable.pageSize, #pageable.sort.toString()}")
    @Transactional(readOnly = true)
    public Page<UserResponse> search(LocalDate dateOfBirth, String phone, String name, String email, Pageable pageable) {
        return userRepository.search(dateOfBirth, phone, name, email, pageable)
                .map(UserResponse::from);
    }
}
