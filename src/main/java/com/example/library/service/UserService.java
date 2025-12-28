package com.example.library.service;

import com.example.library.dto.user.UserCreateRequestDto;
import com.example.library.dto.user.UserResponseDto;
import com.example.library.dto.user.UserShortResponseDto;
import com.example.library.dto.user.UserUpdateRequestDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUserByAdmin(UserCreateRequestDto dto);
    UserResponseDto updateUser(Long id, UserUpdateRequestDto dto);
    void deleteOrBlockUser(Long id, boolean block);
    List<UserShortResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
    UserResponseDto getCurrentUser();
}