package com.project.devconnect.service.impl;

import com.project.devconnect.dto.RegisterRequest;
import com.project.devconnect.dto.RegisterResponse;
import com.project.devconnect.dto.profile.ProfileResponse;
import com.project.devconnect.entity.User;
import com.project.devconnect.repository.UserRepository;
import com.project.devconnect.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.project.devconnect.dto.LoginRequest;
import com.project.devconnect.dto.LoginResponse;
import com.project.devconnect.security.CustomUserDetailsService;
import com.project.devconnect.security.JwtService;
import com.project.devconnect.exception.ResourceAlreadyExistsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import com.project.devconnect.dto.ResetPasswordRequest;

@Service
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserDetailsService customUserDetailsService;

    public UserServiceImpl(UserRepository userRepository, JwtService jwtService, PasswordEncoder passwordEncoder, CustomUserDetailsService customUserDetailsService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.customUserDetailsService = customUserDetailsService;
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
        return new LoginResponse(token, user.getId());
    }

    private User getCurrentUser() {

    Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

    String email = authentication.getName();

    return userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<ProfileResponse> getAllUsers() {

    User currentUser = getCurrentUser();

    List<ProfileResponse> users = userRepository.findAll()
            .stream()
            .filter(user -> !user.getId().equals(currentUser.getId()))
            .map(user -> {

                ProfileResponse dto = new ProfileResponse();

                dto.setId(user.getId());
                dto.setName(user.getName());
                dto.setHeadline(user.getHeadline());
                dto.setCompany(user.getCompany());
                dto.setProfileImage(user.getProfileImage());

                boolean following =
                        currentUser.getFollowing().contains(user);

                dto.setFollowing(following);

                return dto;
            })
            .toList();

    return users;
}

    @Override
    public void followUser(Long userId) {

        User currentUser = getCurrentUser();

        User userToFollow = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (currentUser.getId().equals(userToFollow.getId())) {
            throw new RuntimeException("You cannot follow yourself.");
        }

        if (currentUser.getFollowing().contains(userToFollow)) {
            throw new RuntimeException("Already following this user.");
        }

        currentUser.getFollowing().add(userToFollow);

        userRepository.save(currentUser);
    }

    @Override
    public void unfollowUser(Long userId) {
        User currentUser = getCurrentUser();

    User userToUnfollow = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (currentUser.getId().equals(userToUnfollow.getId())) {
        throw new RuntimeException("You cannot unfollow yourself.");
    }

    if (!currentUser.getFollowing().contains(userToUnfollow)) {
        throw new RuntimeException("You are not following this user.");
    }

    currentUser.getFollowing().remove(userToUnfollow);

    userRepository.save(currentUser);
    }
    @Override
    public void resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
}