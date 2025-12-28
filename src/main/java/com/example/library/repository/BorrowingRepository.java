package com.example.library.repository;

import com.example.library.entity.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {

    List<Borrowing> findByUserId(Long userId);

    List<Borrowing> findByReturnedFalse();

    @Query("SELECT b FROM Borrowing b JOIN FETCH b.user JOIN FETCH b.book WHERE b.id = :id")
    Optional<Borrowing> findByIdWithUserAndBook(Long id);

    Optional<Borrowing> findByBookIdAndReturnedFalse(Long bookId);
}