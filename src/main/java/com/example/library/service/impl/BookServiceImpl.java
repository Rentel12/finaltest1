package com.example.library.service.impl;

import com.example.library.dto.book.BookCreateRequestDto;
import com.example.library.dto.book.BookResponseDto;
import com.example.library.dto.book.BookUpdateRequestDto;
import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.entity.Category;
import com.example.library.exception.EntityNotFoundException;
import com.example.library.mapper.BookMapper;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;

    @Override
    @Transactional
    public BookResponseDto create(BookCreateRequestDto dto) {
        Book book = bookMapper.toEntity(dto);

        if (dto.authorIds() != null) {
            Set<Author> authors = dto.authorIds().stream()
                    .map(id -> authorRepository.findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Author not found: " + id)))
                    .collect(Collectors.toSet());
            book.setAuthors(authors);
        }

        if (dto.categoryIds() != null) {
            Set<Category> categories = dto.categoryIds().stream()
                    .map(id -> categoryRepository.findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Category not found: " + id)))
                    .collect(Collectors.toSet());
            book.setCategories(categories);
        }

        if (dto.totalCopies() != null) {
            book.setTotalCopies(dto.totalCopies());
            book.setAvailableCopies(dto.totalCopies());
        }

        Book saved = bookRepository.save(book);
        return bookMapper.toResponseDto(saved);
    }

    @Override
    @Transactional
    public BookResponseDto update(Long id, BookUpdateRequestDto dto) {
        Book book = bookRepository.findByIdWithAuthorsAndCategories(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));

        if (dto.authorIds() != null) {
            Set<Author> authors = dto.authorIds().stream()
                    .map(aid -> authorRepository.findById(aid)
                            .orElseThrow(() -> new EntityNotFoundException("Author not found: " + aid)))
                    .collect(Collectors.toSet());
            book.setAuthors(authors);
        }

        if (dto.categoryIds() != null) {
            Set<Category> categories = dto.categoryIds().stream()
                    .map(cid -> categoryRepository.findById(cid)
                            .orElseThrow(() -> new EntityNotFoundException("Category not found: " + cid)))
                    .collect(Collectors.toSet());
            book.setCategories(categories);
        }

        bookMapper.updateEntityFromDto(dto, book);

        if (dto.totalCopies() != null) {
            book.setTotalCopies(dto.totalCopies());
        }

        Book updated = bookRepository.save(book);
        return bookMapper.toResponseDto(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new EntityNotFoundException("Book not found");
        }
        bookRepository.deleteById(id);
    }

    @Override
    public BookResponseDto getById(Long id) {
        Book book = bookRepository.findByIdWithAuthorsAndCategories(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        return bookMapper.toResponseDto(book);
    }

    @Override
    public List<BookResponseDto> getAll() {
        return bookRepository.findAllWithAuthorsAndCategories().stream()
                .map(bookMapper::toResponseDto)
                .toList();
    }
}