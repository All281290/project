package com.example.banking.api;

import com.example.banking.exception.ApiException;
import com.example.banking.security.AuthenticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;

final class CurrentUser {

    private CurrentUser() {
    }

    static Long id(Authentication authentication) {
        if (authentication instanceof AuthenticatedUser && authentication.isAuthenticated()) {
            return ((AuthenticatedUser) authentication).getUserId();
        }
        throw new ApiException(HttpStatus.UNAUTHORIZED, "Unauthorized");
    }
}
