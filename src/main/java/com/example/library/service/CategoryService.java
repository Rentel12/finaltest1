package com.example.library.service;

import com.example.library.dto.category.CategoryCreateRequestDto;
import com.example.library.dto.category.CategoryResponseDto;
import com.example.library.dto.category.CategoryUpdateRequestDto;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto create(CategoryCreateRequestDto dto);
    CategoryResponseDto update(Long id, CategoryUpdateRequestDto dto);
    void delete(Long id);
    CategoryResponseDto getById(Long id);
    List<CategoryResponseDto> getAll();
}