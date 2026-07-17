package com.cms.controller;

import com.cms.dto.ComplaintRequest;
import com.cms.entity.Category;
import com.cms.entity.Complaint;
import com.cms.entity.ComplaintPriority;
import com.cms.entity.ComplaintStatus;
import com.cms.entity.User;
import com.cms.service.ComplaintService;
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

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ComplaintController.class)
class ComplaintControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ComplaintService complaintService;

    @Test
    @DisplayName("Create Complaint")
    void testCreateComplaint() throws Exception {

        ComplaintRequest request = new ComplaintRequest();
        request.setTitle("WiFi Issue");
        request.setDescription("Internet not working");
        request.setCategoryId(1L);
        request.setPriority(ComplaintPriority.HIGH);

        Complaint complaint = new Complaint();
        complaint.setId(1L);
        complaint.setTitle("WiFi Issue");

        Mockito.when(complaintService.createComplaint(eq(1L), any(ComplaintRequest.class)))
                .thenReturn(complaint);

        mockMvc.perform(post("/api/complaints/user/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("WiFi Issue"));
    }

    @Test
    @DisplayName("Get All Complaints")
    void testGetAllComplaints() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setId(1L);
        complaint.setTitle("WiFi Issue");

        Mockito.when(complaintService.getAllComplaints())
                .thenReturn(Collections.singletonList(complaint));

        mockMvc.perform(get("/api/complaints"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("WiFi Issue"));
    }

    @Test
    @DisplayName("Get Complaint By ID")
    void testGetComplaintById() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setId(1L);
        complaint.setTitle("WiFi Issue");

        Mockito.when(complaintService.getComplaintById(1L))
                .thenReturn(complaint);

        mockMvc.perform(get("/api/complaints/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("WiFi Issue"));
    }

    @Test
    @DisplayName("Update Complaint Status")
    void testUpdateComplaintStatus() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setId(1L);
        complaint.setStatus(ComplaintStatus.RESOLVED);

        Mockito.when(complaintService.updateStatus(1L, ComplaintStatus.RESOLVED))
                .thenReturn(complaint);

        mockMvc.perform(put("/api/complaints/1/status")
                        .param("status", "RESOLVED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("RESOLVED"));
    }

    @Test
    @DisplayName("Delete Complaint")
    void testDeleteComplaint() throws Exception {

        Mockito.doNothing()
                .when(complaintService)
                .deleteComplaint(1L);

        mockMvc.perform(delete("/api/complaints/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Complaint Not Found")
    void testComplaintNotFound() throws Exception {

        Mockito.when(complaintService.getComplaintById(100L))
                .thenThrow(new RuntimeException("Complaint not found"));

        mockMvc.perform(get("/api/complaints/100"))
                .andExpect(status().isNotFound());
    }

}