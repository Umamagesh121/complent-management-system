package com.cms.repository;

import com.cms.entity.Category;
import com.cms.entity.Complaint;
import com.cms.entity.ComplaintPriority;
import com.cms.entity.ComplaintStatus;
import com.cms.entity.Role;
import com.cms.entity.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ComplaintRepositoryTest {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @DisplayName("Save Complaint Successfully")
    void testSaveComplaint() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        Category category = new Category();
        category.setName("Network");
        category = categoryRepository.save(category);

        User user = new User();
        user.setFullName("John");
        user.setEmail("john@test.com");
        user.setPassword("password");
        user.setPhone("9999999999");
        user.setRole(role);
        user = userRepository.save(user);

        Complaint complaint = new Complaint();
        complaint.setTitle("WiFi Not Working");
        complaint.setDescription("Internet is unavailable.");
        complaint.setStatus(ComplaintStatus.OPEN);
        complaint.setPriority(ComplaintPriority.HIGH);
        complaint.setUser(user);
        complaint.setCategory(category);

        Complaint savedComplaint = complaintRepository.save(complaint);

        assertNotNull(savedComplaint.getId());
        assertEquals("WiFi Not Working", savedComplaint.getTitle());
    }

    @Test
    @DisplayName("Find Complaint By ID")
    void testFindById() {

        Complaint complaint = createComplaint();

        Optional<Complaint> result =
                complaintRepository.findById(complaint.getId());

        assertTrue(result.isPresent());
        assertEquals("WiFi Not Working", result.get().getTitle());
    }

    @Test
    @DisplayName("Find Complaints By User")
    void testFindByUser() {

        Complaint complaint = createComplaint();

        List<Complaint> complaints =
                complaintRepository.findByUser(complaint.getUser());

        assertFalse(complaints.isEmpty());
    }

    @Test
    @DisplayName("Find Complaints By Status")
    void testFindByStatus() {

        createComplaint();

        List<Complaint> complaints =
                complaintRepository.findByStatus(ComplaintStatus.OPEN);

        assertFalse(complaints.isEmpty());
    }

    @Test
    @DisplayName("Find Complaints By Priority")
    void testFindByPriority() {

        createComplaint();

        List<Complaint> complaints =
                complaintRepository.findByPriority(ComplaintPriority.HIGH);

        assertFalse(complaints.isEmpty());
    }

    @Test
    @DisplayName("Delete Complaint")
    void testDeleteComplaint() {

        Complaint complaint = createComplaint();

        complaintRepository.delete(complaint);

        assertFalse(
                complaintRepository.findById(complaint.getId()).isPresent()
        );
    }

    private Complaint createComplaint() {

        Role role = new Role();
        role.setName("ROLE_USER");
        role = roleRepository.save(role);

        Category category = new Category();
        category.setName("Network");
        category = categoryRepository.save(category);

        User user = new User();
        user.setFullName("John");
        user.setEmail("john" + System.currentTimeMillis() + "@test.com");
        user.setPassword("password");
        user.setPhone("9999999999");
        user.setRole(role);
        user = userRepository.save(user);

        Complaint complaint = new Complaint();
        complaint.setTitle("WiFi Not Working");
        complaint.setDescription("Internet is unavailable.");
        complaint.setStatus(ComplaintStatus.OPEN);
        complaint.setPriority(ComplaintPriority.HIGH);
        complaint.setUser(user);
        complaint.setCategory(category);

        return complaintRepository.save(complaint);
    }

}