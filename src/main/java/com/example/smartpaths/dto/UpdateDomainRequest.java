package com.example.smartpaths.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateDomainRequest(
        @NotBlank(message = "Domain is required")
        String currentDomain
) {}