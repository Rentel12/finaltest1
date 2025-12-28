package com.example.library.dto.category;

import jakarta.validation.constraints.NotBlank;

public record CategoryCreateRequestDto(
        @NotBlank String name,
        String description
) {}