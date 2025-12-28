package com.example.library.mapper;

import com.example.library.dto.borrowing.BorrowingResponseDto;
import com.example.library.entity.Borrowing;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BorrowingMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userEmail", source = "user.email")
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    BorrowingResponseDto toResponseDto(Borrowing borrowing);
}