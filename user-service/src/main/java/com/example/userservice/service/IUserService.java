package com.example.userservice.service;

import com.example.userservice.dto.UserRegistrationRequest;
import com.example.userservice.dto.UserResponse;

public interface IUserService {
    UserResponse registerUser(UserRegistrationRequest request);

    UserResponse getUserById(Long userId);
}
