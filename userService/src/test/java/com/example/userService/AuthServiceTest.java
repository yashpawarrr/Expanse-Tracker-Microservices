package com.example.userService;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthServiceImpl authService;

    private RegisterRequest registerRequest;
    private LoginRequest loginRequest;
    private User user;

    @BeforeEach
    void setup() {
        registerRequest = new RegisterRequest("test@test.com", "password123");
        loginRequest = new LoginRequest("test@test.com", "password123");

        user = new User(1L, "test@test.com", "encodedPassword");
    }

    // ✅ Register Success
    @Test
    void register_ShouldCreateUser_WhenEmailNotExists() {
        when(userRepository.findByEmail(registerRequest.getEmail()))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode(registerRequest.getPassword()))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        String response = authService.register(registerRequest);

        assertNotNull(response);
        verify(userRepository, times(1)).save(any(User.class));
    }

    // ❌ Register Fail - Email Exists
    @Test
    void register_ShouldThrowException_WhenEmailExists() {
        when(userRepository.findByEmail(registerRequest.getEmail()))
                .thenReturn(Optional.of(user));

        assertThrows(RuntimeException.class, () ->
                authService.register(registerRequest)
        );

        verify(userRepository, never()).save(any());
    }

    // ✅ Login Success
    @Test
    void login_ShouldReturnToken_WhenCredentialsValid() {
        when(userRepository.findByEmail(loginRequest.getEmail()))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(loginRequest.getPassword(), user.getPassword()))
                .thenReturn(true);

        when(jwtUtil.generateToken(user.getEmail()))
                .thenReturn("mocked-jwt-token");

        String token = authService.login(loginRequest);

        assertEquals("mocked-jwt-token", token);
    }

    // ❌ Login Fail - Wrong Password
    @Test
    void login_ShouldThrowException_WhenPasswordInvalid() {
        when(userRepository.findByEmail(loginRequest.getEmail()))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(loginRequest.getPassword(), user.getPassword()))
                .thenReturn(false);

        assertThrows(RuntimeException.class, () ->
                authService.login(loginRequest)
        );
    }

    // ❌ Login Fail - User Not Found
    @Test
    void login_ShouldThrowException_WhenUserNotFound() {
        when(userRepository.findByEmail(loginRequest.getEmail()))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                authService.login(loginRequest)
        );
    }
}
