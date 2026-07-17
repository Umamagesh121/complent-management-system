package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Attachment;
import com.cms.repository.AttachmentRepository;

@Service
public class AttachmentService {

    private final AttachmentRepository attachmentRepository;


    public AttachmentService(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }


    public List<Attachment> getAllAttachments() {
        return attachmentRepository.findAll();
    }


    public Optional<Attachment> getAttachmentById(Long id) {
        return attachmentRepository.findById(id);
    }


    public List<Attachment> getAttachmentsByComplaint(Long complaintId) {
        return attachmentRepository.findByComplaintId(complaintId);
    }


    public List<Attachment> getAttachmentsByUser(Long userId) {
        return attachmentRepository.findByUploadedById(userId);
    }


    public Attachment saveAttachment(Attachment attachment) {
        return attachmentRepository.save(attachment);
    }


    public void deleteAttachment(Long id) {
        attachmentRepository.deleteById(id);
    }


    public Attachment updateAttachment(Long id, Attachment updated) {
        Attachment existing = attachmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attachment not found: " + id));
        if (updated.getFileName() != null) existing.setFileName(updated.getFileName());
        if (updated.getFileType() != null) existing.setFileType(updated.getFileType());
        if (updated.getFilePath() != null) existing.setFilePath(updated.getFilePath());
        return attachmentRepository.save(existing);
    }

}