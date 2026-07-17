package com.cms.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class NotificationResponse {

    private Long id;

    private String message;

    private boolean read;

    private LocalDateTime createdAt;

    private Long userId;

}