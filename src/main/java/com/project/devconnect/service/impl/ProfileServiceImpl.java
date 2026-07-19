package com.project.devconnect.service.impl;

import com.project.devconnect.dto.profile.ProfileResponse;
import com.project.devconnect.dto.profile.UpdateProfileRequest;
import com.project.devconnect.entity.User;
import com.project.devconnect.repository.UserRepository;
import com.project.devconnect.service.ProfileService;
import org.springframework.stereotype.Service;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;

    public ProfileServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public ProfileResponse getMyProfile(String email) {
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

        return mapToProfileResponse(user);
    }

    @Override
    public ProfileResponse getProfileById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToProfileResponse(user);
    }
    

    @Override
    public ProfileResponse updateProfile(String email, UpdateProfileRequest request) {
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(request.getName());
        user.setHeadline(request.getHeadline());
        user.setBio(request.getBio());
        user.setLocation(request.getLocation());
        user.setCompany(request.getCompany());
        user.setProfileImage(request.getProfileImage());
        user.setSkills(request.getSkills());

        User updatedUser = userRepository.save(user);

        return mapToProfileResponse(updatedUser);
    }
    private ProfileResponse mapToProfileResponse(User user) {

    return ProfileResponse.builder()
            .id(user.getId())
            .name(user.getName())
            .email(user.getEmail())
            .headline(user.getHeadline())
            .bio(user.getBio())
            .location(user.getLocation())
            .company(user.getCompany())
            .profileImage(user.getProfileImage())
            .skills(user.getSkills())
            .build();
    }
}

