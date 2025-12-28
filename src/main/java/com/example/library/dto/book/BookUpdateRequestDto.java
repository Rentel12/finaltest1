package com.example.library.dto.book;

import java.util.Set;

public record BookUpdateRequestDto(
        String title,
        String isbn,
        Integer publicationYear,
        Integer totalCopies,
        Set<Long> authorIds,
        Set<Long> categoryIds
) {}