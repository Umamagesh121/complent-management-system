package com.cms.controller;

import com.cms.dto.ChangePasswordRequest;
import com.cms.dto.UpdateUserRequest;
import com.cms.entity.User;
import com.cms.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Get User Profile")
    void testGetProfile() throws Exception {

        User user = new User();
        user.setId(1L);
        user.setFullName("John Doe");
        user.setEmail("john@test.com");

        Mockito.when(userService.getUserById(anyLong()))
                .thenReturn(user);

        mockMvc.perform(get("/api/users/profile/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName")
                        .value("John Doe"))
                .andExpect(jsonPath("$.email")
                        .value("john@test.com"));
    }

    @Test
    @DisplayName("Update User Profile")
    void testUpdateProfile() throws Exception {

        UpdateUserRequest request = new UpdateUserRequest();
        request.setFullName("John Smith");
        request.setPhone("9999999999");

        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setFullName("John Smith");
        updatedUser.setPhone("9999999999");

        Mockito.when(userService.updateProfile(eq(1L), any(UpdateUserRequest.class)))
                .thenReturn(updatedUser);

        mockMvc.perform(put("/api/users/profile/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName")
                        .value("John Smith"));
    }

    @Test
    @DisplayName("Change Password")
    void testChangePassword() throws Exception {

        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setCurrentPassword("oldPassword");
        request.setNewPassword("newPassword");

        Mockito.doNothing().when(userService)
                .changePassword(
                        eq(1L),
                        eq("oldPassword"),
                        eq("newPassword")
                );

        mockMvc.perform(put("/api/users/change-password/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("User Not Found")
    void testUserNotFound() throws Exception {

        Mockito.when(userService.getUserById(anyLong()))
                .thenThrow(new RuntimeException("User not found"));

        mockMvc.perform(get("/api/users/profile/100"))
                .andExpect(status().isNotFound());
    }

}