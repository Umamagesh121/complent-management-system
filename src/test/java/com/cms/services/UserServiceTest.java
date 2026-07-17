package com.cms.service;

import com.cms.dto.UpdateUserRequest;
import com.cms.entity.User;
import com.cms.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {

        user = new User();

        user.setId(1L);
        user.setFullName("John Doe");
        user.setEmail("john@test.com");
        user.setPassword("encodedPassword");
        user.setPhone("9876543210");

    }

    @Test
    void testGetUserById() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getFullName());

    }

    @Test
    void testGetUserByEmail() {

        when(userRepository.findByEmail("john@test.com"))
                .thenReturn(Optional.of(user));

        User result = userService.getUserByEmail("john@test.com");

        assertEquals("john@test.com", result.getEmail());

    }

    @Test
    void testUpdateProfile() {

        UpdateUserRequest request = new UpdateUserRequest();

        request.setFullName("John Smith");
        request.setPhone("9999999999");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        User updated =
                userService.updateProfile(1L, request);

        assertEquals("John Smith", updated.getFullName());

    }

    @Test
    void testChangePassword() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "oldPassword",
                "encodedPassword"))
                .thenReturn(true);

        when(passwordEncoder.encode("newPassword"))
                .thenReturn("newEncodedPassword");

        userService.changePassword(
                1L,
                "oldPassword",
                "newPassword"
        );

        verify(userRepository, times(1))
                .save(any(User.class));

    }

    @Test
    void testDeleteUser() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        userService.deleteUser(1L);

        verify(userRepository)
                .delete(user);

    }

    @Test
    void testUserNotFound() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {

            userService.getUserById(1L);

        });

    }

}