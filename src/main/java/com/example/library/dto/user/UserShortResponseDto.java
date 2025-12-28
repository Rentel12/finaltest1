package com.example.library.dto.user;

public record UserShortResponseDto(
        Long id,
        String email,
        String firstName,
        String lastName
) {}