package com.example.library.service;

import com.example.library.dto.auth.AuthResponseDto;
import com.example.library.dto.auth.LoginRequestDto;
import com.example.library.dto.auth.RegisterRequestDto;
import com.example.library.entity.Role;
import com.example.library.entity.User;
import com.example.library.exception.BusinessException;
import com.example.library.repository.RoleRepository;
import com.example.library.repository.UserRepository;
import com.example.library.security.JwtTokenProvider;
import com.example.library.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    private RegisterRequestDto registerDto;
    private LoginRequestDto loginDto;
    private User user;
    private Role userRole;

    @BeforeEach
    void setUp() {
        registerDto = new RegisterRequestDto("test@example.com", "password123", "Test", "User");

        loginDto = new LoginRequestDto("test@example.com", "password123");

        userRole = Role.builder()
                .id(1L)
                .name("ROLE_USER")
                .build();

        user = User.builder()
                .id(1L)
                .email("test@example.com")
                .password("encodedPassword")
                .firstName("Test")
                .lastName("User")
                .roles(Set.of(userRole))
                .enabled(true)
                .build();
    }

    @Test
    void register_success() {
        when(userRepository.existsByEmail(registerDto.email())).thenReturn(false);
        when(roleRepository.findByName("ROLE_USER")).thenReturn(Optional.of(userRole));
        when(passwordEncoder.encode(registerDto.password())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(jwtTokenProvider.generateToken(user)).thenReturn("jwt-token-123");

        AuthResponseDto response = authService.register(registerDto);

        assertNotNull(response);
        assertEquals("jwt-token-123", response.token());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_emailAlreadyExists_throwsException() {
        when(userRepository.existsByEmail(registerDto.email())).thenReturn(true);

        assertThrows(BusinessException.class, () -> authService.register(registerDto));
    }

    @Test
    void login_success() {
        Authentication authentication = mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        when(jwtTokenProvider.generateToken(user)).thenReturn("jwt-token-123");

        AuthResponseDto response = authService.login(loginDto);

        assertNotNull(response);
        assertEquals("jwt-token-123", response.token());
    }

    @Test
    void login_invalidCredentials_throwsException() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Bad credentials"));

        assertThrows(BusinessException.class, () -> authService.login(loginDto));
    }
}