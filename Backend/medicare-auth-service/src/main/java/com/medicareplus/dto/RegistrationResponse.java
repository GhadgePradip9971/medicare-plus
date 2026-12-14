
package com.medicareplus.dto;

import com.medicareplus.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RegistrationResponse {

    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
    private String message;
}
