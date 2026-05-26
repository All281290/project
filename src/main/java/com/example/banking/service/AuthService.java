package com.example.banking.service;

import com.example.banking.dto.AuthRequest;
import com.example.banking.dto.AuthResponse;
import com.example.banking.entity.User;
import com.example.banking.exception.ApiException;
import com.example.banking.repository.UserRepository;
import com.example.banking.security.JwtService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional(readOnly = true)
    public AuthResponse login(AuthRequest request) {
        User user = findByLogin(request.getLogin());
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.warn("Failed login for {}", request.getLogin());
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid login or password");
        }
        log.info("User {} authenticated", user.getId());
        return new AuthResponse(jwtService.issueToken(user.getId()));
    }

    private User findByLogin(String login) {
        if (login.contains("@")) {
            return userRepository.findByEmail(login)
                    .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid login or password"));
        }
        return userRepository.findByPhone(login)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid login or password"));
    }
}
