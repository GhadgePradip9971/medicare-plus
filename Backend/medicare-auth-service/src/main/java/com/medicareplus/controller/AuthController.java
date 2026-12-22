package com.medicareplus.controller;

import com.medicareplus.dto.*;
import com.medicareplus.service.AuthenticationService;
import com.medicareplus.service.CurrentUserService;
import com.medicareplus.service.RegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(
        name = "Authentication",
        description = "Patient registration and login APIs"
)
public class AuthController {

  private final AuthenticationService authenticationService;
  private final RegistrationService registrationService;

    private final CurrentUserService currentUserService;



    @PostMapping("/register")
    @Operation(
            summary = "Register a new patient",
            description = "Creates a new patient account with the PATIENT role"
    )
    public ResponseEntity<RegistrationResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegistrationResponse response =
                registrationService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    @Operation(
            summary = "User login",
            description = "Authenticates a user and generates a JWT access token"
    )
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response =
                authenticationService.login(request);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/me")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Get current authenticated user",
            description = "Returns the profile information of the user authenticated by JWT."
    )
    public ResponseEntity<CurrentUserResponse> getCurrentUser(
            Authentication authentication) {

        CurrentUserResponse response =
                currentUserService.getCurrentUser(authentication.getName());

        return ResponseEntity.ok(response);
    }







}
