package com.cms.controller;

import com.cms.entity.Comment;
import com.cms.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public ResponseEntity<List<Comment>> getAllComments() {

        return ResponseEntity.ok(
                commentService.getAllComments()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(
            @PathVariable Long id) {

        return commentService.getCommentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/complaint/{complaintId}")
    public ResponseEntity<List<Comment>> getCommentsByComplaint(
            @PathVariable Long complaintId) {

        return ResponseEntity.ok(
                commentService.getCommentsByComplaint(complaintId)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Comment>> getCommentsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                commentService.getCommentsByUser(userId)
        );
    }

    @PostMapping
    public ResponseEntity<Comment> addComment(
            @RequestBody Comment comment) {

        Comment savedComment =
                commentService.saveComment(comment);

        return new ResponseEntity<>(
                savedComment,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(
            @PathVariable Long id,
            @RequestBody Comment comment) {

        Comment updatedComment =
                commentService.updateComment(id, comment);

        return ResponseEntity.ok(updatedComment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long id) {

        commentService.deleteComment(id);

        return ResponseEntity.noContent().build();
    }

}