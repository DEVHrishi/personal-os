package com.personal.os.identity.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.personal.os.identity.dto.AuthResponse;
import com.personal.os.identity.dto.LoginRequest;
import com.personal.os.identity.entity.User;
import com.personal.os.identity.entity.UserStatus;
import com.personal.os.identity.security.CustomUserDetails;

class AuthServiceTest {

    @Test
    void authenticateNormalizesEmailAndReturnsAuthenticationAndPublicUserDetails() {
        AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
        Authentication authentication = mock(Authentication.class);
        UUID userId = UUID.randomUUID();
        CustomUserDetails userDetails = new CustomUserDetails(
                new User(userId, "user@example.com", "password-hash", "User", UserStatus.ACTIVE));
        when(authenticationManager.authenticate(any(Authentication.class))).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(userDetails);

        AuthService authService = new AuthService(authenticationManager);
        AuthService.AuthenticatedLogin authenticatedLogin =
                authService.authenticate(new LoginRequest(" User@Example.com ", "password"));

        assertSame(authentication, authenticatedLogin.authentication());
        assertEquals(
                new AuthResponse(userId, "user@example.com", "User"),
                authenticatedLogin.response());
        ArgumentCaptor<Authentication> authenticationCaptor = ArgumentCaptor.forClass(Authentication.class);
        verify(authenticationManager).authenticate(authenticationCaptor.capture());

        Authentication submittedAuthentication = authenticationCaptor.getValue();
        assertInstanceOf(UsernamePasswordAuthenticationToken.class, submittedAuthentication);
        assertFalse(submittedAuthentication.isAuthenticated());
        assertEquals("user@example.com", submittedAuthentication.getPrincipal());
        assertEquals("password", submittedAuthentication.getCredentials());
    }
}
