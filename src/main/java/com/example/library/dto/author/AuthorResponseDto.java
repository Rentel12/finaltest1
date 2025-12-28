package com.example.library.dto.author;

import java.time.LocalDate;

public record AuthorResponseDto(
        Long id,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String biography
) {}