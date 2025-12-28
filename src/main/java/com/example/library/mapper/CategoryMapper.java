package com.example.library.mapper;

import com.example.library.dto.category.CategoryCreateRequestDto;
import com.example.library.dto.category.CategoryResponseDto;
import com.example.library.dto.category.CategoryUpdateRequestDto;
import com.example.library.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryCreateRequestDto dto);

    CategoryResponseDto toResponseDto(Category category);

    void updateEntityFromDto(CategoryUpdateRequestDto dto, @MappingTarget Category category);
}