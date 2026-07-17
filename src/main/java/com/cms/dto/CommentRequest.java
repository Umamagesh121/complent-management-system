package com.cms.dto;

import lombok.Data;

@Data
public class CommentRequest {

    private String message;

    private Long complaintId;

    private Long userId;

}