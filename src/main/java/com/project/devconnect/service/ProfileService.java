package com.project.devconnect.service;

import com.project.devconnect.dto.profile.ProfileResponse;
import com.project.devconnect.dto.profile.UpdateProfileRequest;

public interface ProfileService {

    ProfileResponse getMyProfile(String email);

    ProfileResponse getProfileById(Long id);

    ProfileResponse updateProfile(String email, UpdateProfileRequest request);
}