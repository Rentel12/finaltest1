package com.example.library.dto.book;

import com.example.library.dto.author.AuthorResponseDto;
import com.example.library.dto.category.CategoryResponseDto;

import java.util.Set;

public record BookResponseDto(
        Long id,
        String title,
        String isbn,
        Integer publicationYear,
        Integer availableCopies,
        Integer totalCopies,
        Set<AuthorResponseDto> authors,
        Set<CategoryResponseDto> categories
) {}