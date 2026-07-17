package com.cms.controller;

import com.cms.dto.LoginRequest;
import com.cms.dto.RegisterRequest;
import com.cms.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Register User Successfully")
    void testRegisterUser() throws Exception {

        RegisterRequest request = new RegisterRequest();

        request.setFullName("John Doe");
        request.setEmail("john@test.com");
        request.setPassword("password123");
        request.setPhone("9876543210");

        Mockito.when(authService.register(Mockito.any(RegisterRequest.class)))
                .thenReturn(null);

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());

    }

    @Test
    @DisplayName("Login Successfully")
    void testLoginUser() throws Exception {

        LoginRequest request = new LoginRequest();

        request.setEmail("john@test.com");
        request.setPassword("password123");

        Mockito.when(authService.login(Mockito.any(LoginRequest.class)))
                .thenReturn("jwt-token");

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("jwt-token"));

    }

    @Test
    @DisplayName("Invalid Login")
    void testInvalidLogin() throws Exception {

        LoginRequest request = new LoginRequest();

        request.setEmail("invalid@test.com");
        request.setPassword("wrongpassword");

        Mockito.when(authService.login(Mockito.any(LoginRequest.class)))
                .thenThrow(new RuntimeException("Invalid credentials"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());

    }

}