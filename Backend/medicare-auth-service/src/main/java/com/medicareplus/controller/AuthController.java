package com.medicareplus.controller;

import com.medicareplus.dto.AuthResponse;
import com.medicareplus.dto.LoginRequest;
import com.medicareplus.dto.RegisterRequest;
import com.medicareplus.dto.RegistrationResponse;
import com.medicareplus.service.AuthenticationService;
import com.medicareplus.service.RegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

}
