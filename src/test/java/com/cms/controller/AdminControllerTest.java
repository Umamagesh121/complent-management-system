package com.cms.controller;

import com.cms.entity.Complaint;
import com.cms.entity.ComplaintStatus;
import com.cms.entity.User;
import com.cms.service.AdminService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AdminController.class)
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AdminService adminService;

    @Test
    @DisplayName("Get Dashboard Statistics")
    void testDashboard() throws Exception {

        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("totalUsers", 10);
        dashboard.put("totalComplaints", 50);
        dashboard.put("resolvedComplaints", 30);

        Mockito.when(adminService.getDashboardStatistics())
                .thenReturn(dashboard);

        mockMvc.perform(get("/api/admin/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalUsers").value(10))
                .andExpect(jsonPath("$.totalComplaints").value(50))
                .andExpect(jsonPath("$.resolvedComplaints").value(30));
    }

    @Test
    @DisplayName("Get All Users")
    void testGetAllUsers() throws Exception {

        User user = new User();
        user.setId(1L);
        user.setFullName("John Doe");

        Mockito.when(adminService.getAllUsers())
                .thenReturn(Collections.singletonList(user));

        mockMvc.perform(get("/api/admin/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].fullName")
                        .value("John Doe"));
    }

    @Test
    @DisplayName("Get All Complaints")
    void testGetAllComplaints() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setId(1L);
        complaint.setTitle("WiFi Issue");

        Mockito.when(adminService.getAllComplaints())
                .thenReturn(Collections.singletonList(complaint));

        mockMvc.perform(get("/api/admin/complaints"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title")
                        .value("WiFi Issue"));
    }

    @Test
    @DisplayName("Assign Complaint")
    void testAssignComplaint() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setId(1L);

        Mockito.when(adminService.assignComplaint(1L, 2L))
                .thenReturn(complaint);

        mockMvc.perform(put("/api/admin/complaints/1/assign")
                        .param("staffId", "2"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Update Complaint Status")
    void testUpdateComplaintStatus() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setId(1L);
        complaint.setStatus(ComplaintStatus.RESOLVED);

        Mockito.when(
                adminService.updateComplaintStatus(
                        1L,
                        ComplaintStatus.RESOLVED
                )
        ).thenReturn(complaint);

        mockMvc.perform(put("/api/admin/complaints/1/status")
                        .param("status", "RESOLVED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                        .value("RESOLVED"));
    }

}