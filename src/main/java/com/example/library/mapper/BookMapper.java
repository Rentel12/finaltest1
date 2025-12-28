package com.example.library.mapper;

import com.example.library.dto.book.BookCreateRequestDto;
import com.example.library.dto.book.BookResponseDto;
import com.example.library.dto.book.BookUpdateRequestDto;
import com.example.library.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {AuthorMapper.class, CategoryMapper.class})
public interface BookMapper {

    Book toEntity(BookCreateRequestDto dto);

    BookResponseDto toResponseDto(Book book);

    void updateEntityFromDto(BookUpdateRequestDto dto, @MappingTarget Book book);
}