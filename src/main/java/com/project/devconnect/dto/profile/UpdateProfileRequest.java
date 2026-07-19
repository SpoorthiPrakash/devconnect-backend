package com.project.devconnect.dto.profile;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProfileRequest {

    @Size(max = 100)
    private String name;

    @Size(max = 100)
    private String headline;

    @Size(max = 500)
    private String bio;

    @Size(max = 100)
    private String location;

    @Size(max = 100)
    private String company;

    private String profileImage;

    @Size(max = 1000)
    private String skills;
}