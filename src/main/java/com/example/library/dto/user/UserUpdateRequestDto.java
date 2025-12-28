package com.example.library.dto.user;

import jakarta.validation.constraints.Email;

import java.util.Set;

public record UserUpdateRequestDto(
        @Email String email,
        String firstName,
        String lastName,
        Set<String> roleNames
) {}