package com.example.library.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PasswordChangeRequestDto(
        @NotBlank String oldPassword,
        @NotBlank @Size(min = 6) String newPassword
) {}