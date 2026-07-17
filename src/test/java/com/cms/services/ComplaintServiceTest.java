package com.cms.service;

import com.cms.dto.ComplaintRequest;
import com.cms.entity.Category;
import com.cms.entity.Complaint;
import com.cms.entity.ComplaintPriority;
import com.cms.entity.ComplaintStatus;
import com.cms.entity.User;
import com.cms.repository.CategoryRepository;
import com.cms.repository.ComplaintRepository;
import com.cms.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ComplaintServiceTest {

    @Mock
    private ComplaintRepository complaintRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ComplaintService complaintService;

    private Complaint complaint;
    private User user;
    private Category category;

    @BeforeEach
    void setUp() {

        user = new User();
        user.setId(1L);

        category = new Category();
        category.setId(1L);
        category.setName("Network");

        complaint = new Complaint();
        complaint.setId(1L);
        complaint.setTitle("WiFi Issue");
        complaint.setDescription("Internet not working");
        complaint.setStatus(ComplaintStatus.OPEN);
        complaint.setPriority(ComplaintPriority.HIGH);
        complaint.setUser(user);
        complaint.setCategory(category);
    }

    @Test
    void testCreateComplaint() {

        ComplaintRequest request = new ComplaintRequest();
        request.setTitle("WiFi Issue");
        request.setDescription("Internet not working");
        request.setCategoryId(1L);
        request.setPriority(ComplaintPriority.HIGH);

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        when(complaintRepository.save(any(Complaint.class)))
                .thenReturn(complaint);

        Complaint saved =
                complaintService.createComplaint(1L, request);

        assertNotNull(saved);
        assertEquals("WiFi Issue", saved.getTitle());
    }

    @Test
    void testGetComplaintById() {

        when(complaintRepository.findById(1L))
                .thenReturn(Optional.of(complaint));

        Complaint result =
                complaintService.getComplaintById(1L);

        assertEquals("WiFi Issue", result.getTitle());
    }

    @Test
    void testGetAllComplaints() {

        when(complaintRepository.findAll())
                .thenReturn(Arrays.asList(complaint));

        assertEquals(
                1,
                complaintService.getAllComplaints().size()
        );
    }

    @Test
    void testUpdateComplaintStatus() {

        when(complaintRepository.findById(1L))
                .thenReturn(Optional.of(complaint));

        when(complaintRepository.save(any(Complaint.class)))
                .thenReturn(complaint);

        Complaint updated =
                complaintService.updateStatus(
                        1L,
                        ComplaintStatus.RESOLVED
                );

        assertEquals(
                ComplaintStatus.RESOLVED,
                updated.getStatus()
        );
    }

    @Test
    void testDeleteComplaint() {

        when(complaintRepository.findById(1L))
                .thenReturn(Optional.of(complaint));

        complaintService.deleteComplaint(1L);

        verify(complaintRepository)
                .delete(complaint);
    }

    @Test
    void testComplaintNotFound() {

        when(complaintRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {

            complaintService.getComplaintById(100L);

        });
    }

}