package com.example.library.mapper;

import com.example.library.dto.author.AuthorCreateRequestDto;
import com.example.library.dto.author.AuthorResponseDto;
import com.example.library.dto.author.AuthorUpdateRequestDto;
import com.example.library.entity.Author;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    Author toEntity(AuthorCreateRequestDto dto);

    AuthorResponseDto toResponseDto(Author author);

    void updateEntityFromDto(AuthorUpdateRequestDto dto, @MappingTarget Author author);
}