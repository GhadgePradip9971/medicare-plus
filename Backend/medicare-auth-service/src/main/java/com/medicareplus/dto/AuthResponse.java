
package com.medicareplus.dto;

import com.medicareplus.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {

    private Long userId;
    private String email;
    private Role role;
    private String message;
}
