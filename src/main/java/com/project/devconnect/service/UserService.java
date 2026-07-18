package com.project.devconnect.service;

import com.project.devconnect.dto.RegisterRequest;
import com.project.devconnect.dto.RegisterResponse;

public interface UserService {
    RegisterResponse register(RegisterRequest request);
}