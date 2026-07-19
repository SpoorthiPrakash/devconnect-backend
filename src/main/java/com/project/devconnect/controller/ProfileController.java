package com.project.devconnect.controller;

import com.project.devconnect.dto.profile.ProfileResponse;
import com.project.devconnect.dto.profile.UpdateProfileRequest;
import com.project.devconnect.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/me")
    public ResponseEntity<ProfileResponse> getMyProfile(Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(profileService.getMyProfile(email));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileResponse> getProfileById(@PathVariable Long id) {

        return ResponseEntity.ok(profileService.getProfileById(id));
    }

    @PutMapping
    public ResponseEntity<ProfileResponse> updateProfile(
            Authentication authentication,
            @Valid @RequestBody UpdateProfileRequest request) {

        String email = authentication.getName();

        return ResponseEntity.ok(profileService.updateProfile(email, request));
    }
}