package com.example.library.service;

import com.example.library.dto.author.AuthorCreateRequestDto;
import com.example.library.dto.author.AuthorResponseDto;
import com.example.library.dto.author.AuthorUpdateRequestDto;

import java.util.List;

public interface AuthorService {
    AuthorResponseDto create(AuthorCreateRequestDto dto);
    AuthorResponseDto update(Long id, AuthorUpdateRequestDto dto);
    void delete(Long id);
    AuthorResponseDto getById(Long id);
    List<AuthorResponseDto> getAll();
}