package com.example.library.dto.author;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record AuthorCreateRequestDto(
        @NotBlank String firstName,
        @NotBlank String lastName,
        LocalDate birthDate,
        String biography
) {}