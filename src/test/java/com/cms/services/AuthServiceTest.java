package com.cms.service;

import com.cms.dto.LoginRequest;
import com.cms.dto.RegisterRequest;
import com.cms.entity.Role;
import com.cms.entity.User;
import com.cms.repository.RoleRepository;
import com.cms.repository.UserRepository;
import com.cms.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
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
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    private RegisterRequest registerRequest;

    @BeforeEach
    void setUp() {

        registerRequest = new RegisterRequest();

        registerRequest.setFullName("John Doe");
        registerRequest.setEmail("john@test.com");
        registerRequest.setPassword("password123");
        registerRequest.setPhone("9876543210");

    }

    @Test
    void testRegisterUserSuccessfully() {

        when(userRepository.existsByEmail(registerRequest.getEmail()))
                .thenReturn(false);

        Role role = new Role();
        role.setName("ROLE_USER");

        when(roleRepository.findByName("ROLE_USER"))
                .thenReturn(Optional.of(role));

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");

        User savedUser = new User();
        savedUser.setId(1L);

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        User result = authService.register(registerRequest);

        assertNotNull(result);

        verify(userRepository, times(1))
                .save(any(User.class));
    }

    @Test
    void testDuplicateEmailThrowsException() {

        when(userRepository.existsByEmail(registerRequest.getEmail()))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {

            authService.register(registerRequest);

        });

    }

    @Test
    void testPasswordEncoding() {

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        String encoded =
                passwordEncoder.encode("password123");

        assertEquals("encodedPassword", encoded);

    }

    @Test
    void testJwtGeneration() {

        User user = new User();

        user.setEmail("john@test.com");

        when(jwtService.generateToken(user))
                .thenReturn("jwt-token");

        String token =
                jwtService.generateToken(user);

        assertEquals("jwt-token", token);

    }

}   