package com.personal.os.identity.service;

import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.personal.os.identity.dto.AuthResponse;
import com.personal.os.identity.dto.LoginRequest;
import com.personal.os.identity.security.CustomUserDetails;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;

    public AuthService(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public AuthenticatedLogin authenticate(LoginRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(email, request.password()));
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        AuthResponse response = new AuthResponse(
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getDisplayName());
        return new AuthenticatedLogin(authentication, response);
    }

    public record AuthenticatedLogin(Authentication authentication, AuthResponse response) {
    }
}
