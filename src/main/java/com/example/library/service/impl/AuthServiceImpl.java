package com.example.library.service.impl;

import com.example.library.dto.auth.AuthResponseDto;
import com.example.library.dto.auth.LoginRequestDto;
import com.example.library.dto.auth.PasswordChangeRequestDto;
import com.example.library.dto.auth.RegisterRequestDto;
import com.example.library.entity.Role;
import com.example.library.entity.User;
import com.example.library.exception.BusinessException;
import com.example.library.repository.RoleRepository;
import com.example.library.repository.UserRepository;
import com.example.library.security.JwtTokenProvider;
import com.example.library.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponseDto register(RegisterRequestDto dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new BusinessException("Email уже зарегистрирован");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new BusinessException("Роль USER не найдена"));

        User user = User.builder()
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .roles(Set.of(userRole))
                .enabled(true)  // ← Важно: пользователь сразу активен
                .build();

        User savedUser = userRepository.save(user);

        String token = jwtTokenProvider.generateToken(savedUser);
        return new AuthResponseDto(token);
    }

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.email(), dto.password())
            );

            User user = (User) authentication.getPrincipal();
            String token = jwtTokenProvider.generateToken(user);
            return new AuthResponseDto(token);
        } catch (BadCredentialsException e) {
            throw new BusinessException("Неверный email или пароль");
        } catch (DisabledException e) {
            throw new BusinessException("Аккаунт заблокирован");
        } catch (Exception e) {
            throw new BusinessException("Ошибка аутентификации: " + e.getMessage());
        }
    }

    @Override
    public void changePassword(PasswordChangeRequestDto dto, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new BusinessException("Пользователь не найден"));

        if (!passwordEncoder.matches(dto.oldPassword(), user.getPassword())) {
            throw new BusinessException("Старый пароль неверный");
        }

        user.setPassword(passwordEncoder.encode(dto.newPassword()));
        userRepository.save(user);
    }
}