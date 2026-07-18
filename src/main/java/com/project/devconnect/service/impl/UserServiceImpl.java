package com.project.devconnect.service.impl;

import com.project.devconnect.dto.RegisterRequest;
import com.project.devconnect.dto.RegisterResponse;
import com.project.devconnect.entity.User;
import com.project.devconnect.repository.UserRepository;
import com.project.devconnect.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.project.devconnect.dto.LoginRequest;
import com.project.devconnect.dto.LoginResponse;
import com.project.devconnect.security.JwtService;
import com.project.devconnect.exception.ResourceAlreadyExistsException;

@Service
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    
    @Override
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ResourceAlreadyExistsException("Email already registered");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        return new RegisterResponse(user.getId(), user.getName(), user.getEmail(), "User registered successfully");
    }
    @Override
    public LoginResponse login(LoginRequest request) { 
        
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse(token);
    }
}