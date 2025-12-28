package com.example.library.dto.borrowing;

import java.time.LocalDate;

public record BorrowingResponseDto(
        Long id,
        Long userId,
        String userEmail,
        Long bookId,
        String bookTitle,
        LocalDate borrowDate,
        LocalDate dueDate,
        LocalDate returnDate,
        boolean returned
) {}