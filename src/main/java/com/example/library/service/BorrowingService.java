package com.example.library.service;

import com.example.library.dto.borrowing.BorrowingRequestDto;
import com.example.library.dto.borrowing.BorrowingResponseDto;

import java.util.List;

public interface BorrowingService {
    BorrowingResponseDto borrowBook(BorrowingRequestDto dto, String userEmail);
    BorrowingResponseDto returnBook(Long borrowingId);
    List<BorrowingResponseDto> getCurrentUserBorrowings(String userEmail);
    List<BorrowingResponseDto> getAllActiveBorrowings();
}