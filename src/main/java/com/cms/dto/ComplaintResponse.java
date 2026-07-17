package com.cms.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ComplaintResponse {

    private Long id;

    private String complaintNumber;

    private String title;

    private String description;

    private String status;

    private String priority;

    private String category;

    private String createdBy;

    private LocalDateTime createdAt;

}