
package com.medicareplus.service;

import com.medicareplus.dto.RegisterRequest;
import com.medicareplus.dto.RegistrationResponse;

public interface RegistrationService {

    RegistrationResponse registerUser(RegisterRequest request);
}
