package com.example.library.service;

import com.example.library.dto.book.BookCreateRequestDto;
import com.example.library.dto.book.BookResponseDto;
import com.example.library.dto.book.BookUpdateRequestDto;

import java.util.List;

public interface BookService {
    BookResponseDto create(BookCreateRequestDto dto);
    BookResponseDto update(Long id, BookUpdateRequestDto dto);
    void delete(Long id);
    BookResponseDto getById(Long id);
    List<BookResponseDto> getAll();
}