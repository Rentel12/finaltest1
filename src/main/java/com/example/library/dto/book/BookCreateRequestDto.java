package com.example.library.dto.book;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record BookCreateRequestDto(
        @NotBlank String title,
        String isbn,
        Integer publicationYear,
        Integer totalCopies,
        Set<Long> authorIds,
        Set<Long> categoryIds
) {}