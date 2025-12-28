package com.example.library.dto.author;

import java.time.LocalDate;

public record AuthorUpdateRequestDto(
        String firstName,
        String lastName,
        LocalDate birthDate,
        String biography
) {}