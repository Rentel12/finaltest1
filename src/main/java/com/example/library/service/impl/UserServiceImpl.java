package com.example.library.service.impl;

import com.example.library.dto.user.UserCreateRequestDto;
import com.example.library.dto.user.UserResponseDto;
import com.example.library.dto.user.UserShortResponseDto;
import com.example.library.dto.user.UserUpdateRequestDto;
import com.example.library.entity.Role;
import com.example.library.entity.User;
import com.example.library.exception.EntityNotFoundException;
import com.example.library.mapper.UserMapper;
import com.example.library.repository.RoleRepository;
import com.example.library.repository.UserRepository;
import com.example.library.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponseDto createUserByAdmin(UserCreateRequestDto dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Set<Role> roles = dto.roleNames().stream()
                .map(name -> roleRepository.findByName(name)
                        .orElseThrow(() -> new EntityNotFoundException("Role not found: " + name)))
                .collect(Collectors.toSet());

        User user = User.builder()
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .roles(roles)
                .enabled(true)
                .build();

        User saved = userRepository.save(user);
        return userMapper.toResponseDto(saved);
    }

    @Override
    @Transactional
    public UserResponseDto updateUser(Long id, UserUpdateRequestDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (dto.email() != null && !dto.email().equals(user.getEmail())) {
            if (userRepository.existsByEmail(dto.email())) {
                throw new IllegalArgumentException("Email already exists");
            }
        }

        Set<Role> roles = dto.roleNames() != null ?
                dto.roleNames().stream()
                        .map(name -> roleRepository.findByName(name)
                                .orElseThrow(() -> new EntityNotFoundException("Role not found: " + name)))
                        .collect(Collectors.toSet()) :
                user.getRoles();

        userMapper.updateEntityFromDto(dto, user);
        user.setRoles(roles);

        User updated = userRepository.save(user);
        return userMapper.toResponseDto(updated);
    }

    @Override
    @Transactional
    public void deleteOrBlockUser(Long id, boolean block) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (block) {
            user.setEnabled(false);
        } else {
            userRepository.delete(user);
        }
    }

    @Override
    public List<UserShortResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toShortResponseDto)
                .toList();
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return userMapper.toResponseDto(user);
    }

    @Override
    public UserResponseDto getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return userMapper.toResponseDto(user);
    }
}