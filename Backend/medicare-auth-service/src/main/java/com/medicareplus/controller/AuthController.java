package com.medicareplus.controller;

import com.medicareplus.dto.RegisterRequest;
import com.medicareplus.dto.RegistrationResponse;
import com.medicareplus.service.AuthenticationService;
import com.medicareplus.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthenticationService authenticationService;
  private final RegistrationService registrationService;



    @PostMapping("/register")
//    @Operation(
//            summary = "Register a new patient",
//            description = "Creates a new patient account with the PATIENT role"
//    )
    public ResponseEntity<RegistrationResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegistrationResponse response =
                registrationService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

}
