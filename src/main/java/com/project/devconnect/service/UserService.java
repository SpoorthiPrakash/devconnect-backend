package com.project.devconnect.service;

import com.project.devconnect.dto.RegisterRequest;
import com.project.devconnect.dto.RegisterResponse;
import com.project.devconnect.dto.profile.ProfileResponse;
import com.project.devconnect.dto.LoginRequest;
import com.project.devconnect.dto.LoginResponse;
import com.project.devconnect.security.JwtService;
import java.util.List;
import com.project.devconnect.dto.ResetPasswordRequest;

public interface UserService {
    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    List<ProfileResponse> getAllUsers();
    
    void followUser(Long userId);

    void unfollowUser(Long userId);

    void resetPassword(ResetPasswordRequest request);
}