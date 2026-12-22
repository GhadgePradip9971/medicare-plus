
package com.medicareplus.service;

import com.medicareplus.dto.CurrentUserResponse;

public interface CurrentUserService {

    CurrentUserResponse getCurrentUser(String email);
}
