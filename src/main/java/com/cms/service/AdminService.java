package com.cms.service;

import com.cms.entity.Complaint;
import com.cms.entity.User;
import com.cms.repository.ComplaintRepository;
import com.cms.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final ComplaintRepository complaintRepository;

    public AdminService(UserRepository userRepository,
                        ComplaintRepository complaintRepository) {
        this.userRepository = userRepository;
        this.complaintRepository = complaintRepository;
    }


    /**
     * Dashboard statistics: total users, total/open/resolved complaints.
     */
    public Map<String, Object> getDashboardStatistics() {

        Map<String, Object> stats = new HashMap<>();

        stats.put("totalUsers",        userRepository.count());
        stats.put("totalComplaints",   complaintRepository.count());
        stats.put("openComplaints",    complaintRepository.findByStatus("Pending").size());
        stats.put("resolvedComplaints",complaintRepository.findByStatus("Resolved").size());
        stats.put("inProgressComplaints", complaintRepository.findByStatus("In Progress").size());

        return stats;
    }


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }


    /**
     * Most recent 10 complaints.
     */
    public List<Complaint> getRecentComplaints() {
        return complaintRepository.findAll(
                PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "createdAt"))
        ).getContent();
    }


    /**
     * Report: complaint count grouped by category name.
     */
    public Map<String, Long> getCategoryReport() {

        return complaintRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        c -> c.getCategory() != null
                                ? c.getCategory().getCategoryName()
                                : "Uncategorized",
                        Collectors.counting()
                ));
    }


    /**
     * Report: complaint count grouped by department name.
     */
    public Map<String, Long> getDepartmentReport() {

        return complaintRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        c -> c.getDepartment() != null
                                ? c.getDepartment().getDepartmentName()
                                : "Unassigned",
                        Collectors.counting()
                ));
    }


    /**
     * Report: complaint count grouped by status.
     */
    public Map<String, Long> getStatusReport() {

        return complaintRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        Complaint::getStatus,
                        Collectors.counting()
                ));
    }


    /**
     * Update complaint status (admin action).
     */
    public Complaint updateComplaintStatus(Long id, String status) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found: " + id));

        complaint.setStatus(status);

        return complaintRepository.save(complaint);
    }

}
