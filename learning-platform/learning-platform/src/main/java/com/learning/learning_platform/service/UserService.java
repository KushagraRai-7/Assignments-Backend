package com.learning.learning_platform.service;

import com.learning.learning_platform.dto.UserRequest;
import com.learning.learning_platform.dto.UserResponse;

public interface UserService {
    UserResponse registerUser(UserRequest request);
    UserResponse getUserByEmail(String email);
}
