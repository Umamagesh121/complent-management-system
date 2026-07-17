package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Comment;
import com.cms.repository.CommentRepository;

@Service
public class CommentService {

    private final CommentRepository commentRepository;


    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }


    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }


    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }


    public List<Comment> getCommentsByComplaint(Long complaintId) {
        return commentRepository.findByComplaintId(complaintId);
    }


    public List<Comment> getCommentsByUser(Long userId) {
        return commentRepository.findByUserId(userId);
    }


    public Comment saveComment(Comment comment) {
        return commentRepository.save(comment);
    }


    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }

}