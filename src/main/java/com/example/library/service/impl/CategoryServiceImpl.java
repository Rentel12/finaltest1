package com.example.library.service.impl;

import com.example.library.dto.category.CategoryCreateRequestDto;
import com.example.library.dto.category.CategoryResponseDto;
import com.example.library.dto.category.CategoryUpdateRequestDto;
import com.example.library.entity.Category;
import com.example.library.exception.EntityNotFoundException;
import com.example.library.mapper.CategoryMapper;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryResponseDto create(CategoryCreateRequestDto dto) {
        if (categoryRepository.existsByName(dto.name())) {
            throw new IllegalArgumentException("Category with this name already exists");
        }
        Category category = categoryMapper.toEntity(dto);
        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponseDto(saved);
    }

    @Override
    @Transactional
    public CategoryResponseDto update(Long id, CategoryUpdateRequestDto dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        if (dto.name() != null && !dto.name().equals(category.getName())) {
            if (categoryRepository.existsByName(dto.name())) {
                throw new IllegalArgumentException("Category with this name already exists");
            }
        }

        categoryMapper.updateEntityFromDto(dto, category);
        Category updated = categoryRepository.save(category);
        return categoryMapper.toResponseDto(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new EntityNotFoundException("Category not found");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    public CategoryResponseDto getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));
        return categoryMapper.toResponseDto(category);
    }

    @Override
    public List<CategoryResponseDto> getAll() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponseDto)
                .toList();
    }
}