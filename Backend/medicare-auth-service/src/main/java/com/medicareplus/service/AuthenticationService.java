package com.medicareplus.service;

import com.medicareplus.dto.AuthResponse;
import com.medicareplus.dto.LoginRequest;

public interface AuthenticationService {
    AuthResponse login(LoginRequest request);
    
}
