package com.example.library.controller;

import com.example.library.dto.user.UserResponseDto;
import com.example.library.dto.user.UserUpdateRequestDto;
import com.example.library.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getCurrentUser() {
        return ResponseEntity.ok(userService.getCurrentUser());
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponseDto> updateCurrentUser(@Valid @RequestBody UserUpdateRequestDto dto) {
        // Для текущего пользователя можно обновить только профиль, без ролей
        // Но для простоты используем updateUser с ограничениями в сервисе, если нужно
        return ResponseEntity.ok(userService.updateUser(userService.getCurrentUser().id(), dto));
    }
}