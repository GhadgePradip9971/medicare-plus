package com.medicareplus.service.impl;

import com.medicareplus.dto.AuthResponse;
import com.medicareplus.dto.LoginRequest;
import com.medicareplus.entity.User;
import com.medicareplus.exception.AccountDisabledException;
import com.medicareplus.exception.InvalidCredentialsException;
import com.medicareplus.repository.UserRepository;
import com.medicareplus.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {

        String normalizedEmail = request.getEmail()
                .trim()
                .toLowerCase();

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new InvalidCredentialsException(
                        "Invalid email or password"
                ));

        if (!user.isEnabled() || !user.isAccountNonLocked()) {
            throw new AccountDisabledException(
                    "Your account is disabled or locked. Please contact support."
            );
        }

        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );
        if (!passwordMatches) {
            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }

        return new AuthResponse(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                "Login successful"
        );
    }
}
