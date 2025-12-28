package com.example.library.service;

import com.example.library.dto.auth.AuthResponseDto;
import com.example.library.dto.auth.LoginRequestDto;
import com.example.library.dto.auth.PasswordChangeRequestDto;
import com.example.library.dto.auth.RegisterRequestDto;

public interface AuthService {

    /**
     * Регистрация нового пользователя
     * @param dto данные для регистрации
     * @return JWT-токен
     */
    AuthResponseDto register(RegisterRequestDto dto);

    /**
     * Аутентификация (логин)
     * @param dto данные для входа
     * @return JWT-токен
     */
    AuthResponseDto login(LoginRequestDto dto);

    /**
     * Смена пароля для текущего пользователя
     * @param dto старый и новый пароль
     * @param userEmail email текущего пользователя (из SecurityContext)
     */
    void changePassword(PasswordChangeRequestDto dto, String userEmail);
}