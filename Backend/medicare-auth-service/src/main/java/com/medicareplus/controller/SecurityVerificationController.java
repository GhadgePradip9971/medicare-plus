
package com.medicareplus.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
public class SecurityVerificationController {

    @GetMapping("/security-check")
    @PreAuthorize("hasRole('ADMIN')")
    public String verifyAdminAccess() {
        return "RBAC verification successful: ADMIN access granted.";
    }
}
