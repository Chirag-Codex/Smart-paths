package com.example.smartpaths.dto;

public record AuthResponse(
        String token,
        String email,
        String firstName,
        String lastName,
        String role,
        String currentDomain,
        Integer progressPercentage
) {}