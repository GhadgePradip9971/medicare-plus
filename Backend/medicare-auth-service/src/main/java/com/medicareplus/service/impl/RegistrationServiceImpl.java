package com.medicareplus.service.impl;

import com.medicareplus.dto.RegisterRequest;
import com.medicareplus.dto.RegistrationResponse;
import com.medicareplus.entity.User;
import com.medicareplus.enums.Role;
import com.medicareplus.exception.EmailAlreadyRegisteredException;
import com.medicareplus.repository.UserRepository;
import com.medicareplus.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override

    @Transactional
    public RegistrationResponse registerUser(RegisterRequest request) {

        String normalizedEmail = request.getEmail()
                .trim()
                .toLowerCase();


        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyRegisteredException("An account with this email address already exists");

        }

        User user = new User();

        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(normalizedEmail);


        // Never store the raw password.
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        // Public registration is restricted to the PATIENT role.
        user.setRole(Role.PATIENT);

        user.setEnabled(true);
        user.setAccountNonLocked(true);

        User savedUser = userRepository.save(user);

        return new RegistrationResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                "Patient account registered successfully"
        );
    }
}