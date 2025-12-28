package com.example.library.service.impl;

import com.example.library.dto.borrowing.BorrowingRequestDto;
import com.example.library.dto.borrowing.BorrowingResponseDto;
import com.example.library.entity.Book;
import com.example.library.entity.Borrowing;
import com.example.library.entity.User;
import com.example.library.exception.BusinessException;
import com.example.library.exception.EntityNotFoundException;
import com.example.library.mapper.BorrowingMapper;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowingRepository;
import com.example.library.repository.UserRepository;
import com.example.library.service.BorrowingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BorrowingServiceImpl implements BorrowingService {

    private final BorrowingRepository borrowingRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final BorrowingMapper borrowingMapper;

    @Override
    @Transactional
    public BorrowingResponseDto borrowBook(BorrowingRequestDto dto, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Book book = bookRepository.findById(dto.bookId())
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));

        if (borrowingRepository.findByBookIdAndReturnedFalse(book.getId()).isPresent()) {
            throw new BusinessException("Book is already borrowed");
        }

        if (book.getAvailableCopies() <= 0) {
            throw new BusinessException("No available copies");
        }

        Borrowing borrowing = Borrowing.builder()
                .user(user)
                .book(book)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusWeeks(2))
                .returned(false)
                .build();

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Borrowing saved = borrowingRepository.save(borrowing);
        return borrowingMapper.toResponseDto(saved);
    }

    @Override
    @Transactional
    public BorrowingResponseDto returnBook(Long borrowingId) {
        Borrowing borrowing = borrowingRepository.findByIdWithUserAndBook(borrowingId)
                .orElseThrow(() -> new EntityNotFoundException("Borrowing not found"));

        if (borrowing.isReturned()) {
            throw new BusinessException("Book already returned");
        }

        borrowing.setReturned(true);
        borrowing.setReturnDate(LocalDate.now());

        Book book = borrowing.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        Borrowing updated = borrowingRepository.save(borrowing);
        return borrowingMapper.toResponseDto(updated);
    }

    @Override
    public List<BorrowingResponseDto> getCurrentUserBorrowings(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return borrowingRepository.findByUserId(user.getId()).stream()
                .map(borrowingMapper::toResponseDto)
                .toList();
    }

    @Override
    public List<BorrowingResponseDto> getAllActiveBorrowings() {
        return borrowingRepository.findByReturnedFalse().stream()
                .map(borrowingMapper::toResponseDto)
                .toList();
    }
}