package com.project.devconnect.service;

import com.project.devconnect.dto.RegisterRequest;
import com.project.devconnect.dto.RegisterResponse;
import com.project.devconnect.dto.LoginRequest;
import com.project.devconnect.dto.LoginResponse;
import com.project.devconnect.security.JwtService;

public interface UserService {
    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
    
    void followUser(Long userId);

    void unfollowUser(Long userId);
}