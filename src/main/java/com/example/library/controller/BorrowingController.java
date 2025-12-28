package com.example.library.controller;

import com.example.library.dto.borrowing.BorrowingRequestDto;
import com.example.library.dto.borrowing.BorrowingResponseDto;
import com.example.library.service.BorrowingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowings")
@RequiredArgsConstructor
public class BorrowingController {

    private final BorrowingService borrowingService;

    @PostMapping
    public ResponseEntity<BorrowingResponseDto> borrowBook(@Valid @RequestBody BorrowingRequestDto dto,
                                                           Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(borrowingService.borrowBook(dto, authentication.getName()));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<BorrowingResponseDto> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(borrowingService.returnBook(id));
    }

    @GetMapping("/my")
    public ResponseEntity<List<BorrowingResponseDto>> getMyBorrowings(Authentication authentication) {
        return ResponseEntity.ok(borrowingService.getCurrentUserBorrowings(authentication.getName()));
    }

    @GetMapping("/active")
    public ResponseEntity<List<BorrowingResponseDto>> getAllActiveBorrowings() {
        return ResponseEntity.ok(borrowingService.getAllActiveBorrowings());
    }
}