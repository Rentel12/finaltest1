package com.example.library.service.impl;

import com.example.library.dto.author.AuthorCreateRequestDto;
import com.example.library.dto.author.AuthorResponseDto;
import com.example.library.dto.author.AuthorUpdateRequestDto;
import com.example.library.entity.Author;
import com.example.library.exception.EntityNotFoundException;
import com.example.library.mapper.AuthorMapper;
import com.example.library.repository.AuthorRepository;
import com.example.library.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Override
    @Transactional
    public AuthorResponseDto create(AuthorCreateRequestDto dto) {
        Author author = authorMapper.toEntity(dto);
        Author saved = authorRepository.save(author);
        return authorMapper.toResponseDto(saved);
    }

    @Override
    @Transactional
    public AuthorResponseDto update(Long id, AuthorUpdateRequestDto dto) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found"));

        authorMapper.updateEntityFromDto(dto, author);
        Author updated = authorRepository.save(author);
        return authorMapper.toResponseDto(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new EntityNotFoundException("Author not found");
        }
        authorRepository.deleteById(id);
    }

    @Override
    public AuthorResponseDto getById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found"));
        return authorMapper.toResponseDto(author);
    }

    @Override
    public List<AuthorResponseDto> getAll() {
        return authorRepository.findAll().stream()
                .map(authorMapper::toResponseDto)
                .toList();
    }
}