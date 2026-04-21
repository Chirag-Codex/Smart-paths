package com.example.smartpaths.dto;

import java.time.LocalDateTime;

public record UserProfileResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String role,
        String currentDomain,
        Integer progressPercentage,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}