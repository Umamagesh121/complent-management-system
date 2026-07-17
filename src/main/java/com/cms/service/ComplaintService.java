package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Complaint;
import com.cms.repository.ComplaintRepository;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;


    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }


    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }


    public Optional<Complaint> getComplaintById(Long id) {
        return complaintRepository.findById(id);
    }


    public Optional<Complaint> getComplaintByNumber(String complaintNumber) {
        return complaintRepository.findByComplaintNumber(complaintNumber);
    }


    public List<Complaint> getComplaintsByStatus(String status) {
        return complaintRepository.findByStatus(status);
    }


    public List<Complaint> getComplaintsByPriority(String priority) {
        return complaintRepository.findByPriority(priority);
    }


    public List<Complaint> getComplaintsByUser(Long userId) {
        return complaintRepository.findByUserId(userId);
    }


    public List<Complaint> getComplaintsByCategory(Long categoryId) {
        return complaintRepository.findByCategoryId(categoryId);
    }


    public Complaint saveComplaint(Complaint complaint) {
        return complaintRepository.save(complaint);
    }


    /**
     * Full update of a complaint by ID.
     */
    public Complaint updateComplaint(Long id, Complaint updated) {

        Complaint existing = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found: " + id));

        if (updated.getTitle()       != null) existing.setTitle(updated.getTitle());
        if (updated.getDescription() != null) existing.setDescription(updated.getDescription());
        if (updated.getStatus()      != null) existing.setStatus(updated.getStatus());
        if (updated.getPriority()    != null) existing.setPriority(updated.getPriority());
        if (updated.getLocation()    != null) existing.setLocation(updated.getLocation());
        if (updated.getResolution()  != null) existing.setResolution(updated.getResolution());

        return complaintRepository.save(existing);
    }


    /**
     * Update only the status of a complaint.
     */
    public Complaint updateComplaintStatus(Long id, String status) {

        Complaint existing = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found: " + id));

        existing.setStatus(status);

        return complaintRepository.save(existing);
    }


    public void deleteComplaint(Long id) {
        complaintRepository.deleteById(id);
    }


    public boolean existsByComplaintNumber(String complaintNumber) {
        return complaintRepository.existsByComplaintNumber(complaintNumber);
    }

}