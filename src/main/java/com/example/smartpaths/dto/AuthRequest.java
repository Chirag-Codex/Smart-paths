package com.example.smartpaths.dto;

public record AuthRequest(
        String email,
        String password
) {}