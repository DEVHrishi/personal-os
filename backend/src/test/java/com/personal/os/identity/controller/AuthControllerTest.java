package com.personal.os.identity.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.context.SecurityContextRepository;

import com.personal.os.identity.dto.AuthResponse;
import com.personal.os.identity.dto.LoginRequest;
import com.personal.os.identity.entity.User;
import com.personal.os.identity.entity.UserStatus;
import com.personal.os.identity.security.CustomUserDetails;
import com.personal.os.identity.service.AuthService;

class AuthControllerTest {
    private final AuthService authService = mock(AuthService.class);
    private final SessionAuthenticationStrategy sessionAuthenticationStrategy = mock(SessionAuthenticationStrategy.class);
    private final SecurityContextRepository securityContextRepository = mock(SecurityContextRepository.class);
    private final SecurityContextLogoutHandler logoutHandler = mock(SecurityContextLogoutHandler.class);
    private final AuthController authController = new AuthController(
            authService,
            sessionAuthenticationStrategy,
            securityContextRepository,
            logoutHandler);

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void loginSetsAndPersistsFreshSecurityContext() {
        LoginRequest loginRequest = new LoginRequest("user@example.com", "password");
        Authentication authentication = mock(Authentication.class);
        AuthResponse authResponse = new AuthResponse(UUID.randomUUID(), "user@example.com", "User");
        when(authService.authenticate(loginRequest))
                .thenReturn(new AuthService.AuthenticatedLogin(authentication, authResponse));
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        AuthResponse result = authController.login(loginRequest, request, response);

        assertEquals(authResponse, result);
        SecurityContext context = SecurityContextHolder.getContext();
        assertSame(authentication, context.getAuthentication());
        ArgumentCaptor<SecurityContext> contextCaptor = ArgumentCaptor.forClass(SecurityContext.class);
        InOrder inOrder = inOrder(sessionAuthenticationStrategy, securityContextRepository);
        inOrder.verify(sessionAuthenticationStrategy)
                .onAuthentication(same(authentication), same(request), same(response));
        inOrder.verify(securityContextRepository)
                .saveContext(contextCaptor.capture(), same(request), same(response));
        assertSame(context, contextCaptor.getValue());
    }

    @Test
    void meReturnsAuthenticatedUsersPublicDetails() {
        UUID userId = UUID.randomUUID();
        CustomUserDetails userDetails = new CustomUserDetails(
                new User(userId, "user@example.com", "password-hash", "User", UserStatus.ACTIVE));
        Authentication authentication = mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(userDetails);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        AuthResponse response = authController.me();

        assertEquals(new AuthResponse(userId, "user@example.com", "User"), response);
    }

    @Test
    void logoutDelegatesToSecurityContextLogoutHandler() {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        Authentication authentication = mock(Authentication.class);

        authController.logout(request, response, authentication);

        verify(logoutHandler).logout(request, response, authentication);
    }
}
