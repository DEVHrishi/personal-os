package com.personal.os.identity.service;

import java.util.Locale;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.personal.os.identity.entity.User;
import com.personal.os.identity.entity.UserStatus;
import com.personal.os.identity.repository.UserRepository;

@Component
public class AdminBootstrap implements ApplicationRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${APP_BOOTSTRAP_ENABLED:false}")
    private boolean bootstrapEnabled;

    @Value("${BOOTSTRAP_ADMIN_EMAIL:}")
    private String adminEmail;

    @Value("${BOOTSTRAP_ADMIN_PASSWORD:}")
    private String adminPassword;

    @Value("${BOOTSTRAP_ADMIN_DISPLAY_NAME:}")
    private String adminDisplayName;

    public AdminBootstrap(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!bootstrapEnabled) {
            return;
        }

        if (userRepository.count() > 0) {
            return;
        }

        requireNonBlank(adminEmail, "BOOTSTRAP_ADMIN_EMAIL");
        requireNonBlank(adminPassword, "BOOTSTRAP_ADMIN_PASSWORD");
        requireNonBlank(adminDisplayName, "BOOTSTRAP_ADMIN_DISPLAY_NAME");

        User admin = new User(
                UUID.randomUUID(),
                adminEmail.trim().toLowerCase(Locale.ROOT),
                passwordEncoder.encode(adminPassword),
                adminDisplayName.trim(),
                UserStatus.ACTIVE);

        userRepository.save(admin);
    }

    private void requireNonBlank(String value, String propertyName) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(propertyName + " must not be blank when admin bootstrap is enabled");
        }
    }
}
