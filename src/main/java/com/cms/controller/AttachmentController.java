package com.cms.controller;

import com.cms.entity.Attachment;
import com.cms.service.AttachmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attachments")
@CrossOrigin(origins = "*")
public class AttachmentController {

    private final AttachmentService attachmentService;

    public AttachmentController(AttachmentService attachmentService) {
        this.attachmentService = attachmentService;
    }

    @GetMapping
    public ResponseEntity<List<Attachment>> getAllAttachments() {

        return ResponseEntity.ok(
                attachmentService.getAllAttachments()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Attachment> getAttachmentById(
            @PathVariable Long id) {

        return attachmentService.getAttachmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/complaint/{complaintId}")
    public ResponseEntity<List<Attachment>> getAttachmentsByComplaint(
            @PathVariable Long complaintId) {

        return ResponseEntity.ok(
                attachmentService.getAttachmentsByComplaint(complaintId)
        );
    }

    @PostMapping
    public ResponseEntity<Attachment> uploadAttachment(
            @RequestBody Attachment attachment) {

        Attachment savedAttachment =
                attachmentService.saveAttachment(attachment);

        return new ResponseEntity<>(
                savedAttachment,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Attachment> updateAttachment(
            @PathVariable Long id,
            @RequestBody Attachment attachment) {

        Attachment updatedAttachment =
                attachmentService.updateAttachment(id, attachment);

        return ResponseEntity.ok(updatedAttachment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttachment(
            @PathVariable Long id) {

        attachmentService.deleteAttachment(id);

        return ResponseEntity.noContent().build();
    }

}