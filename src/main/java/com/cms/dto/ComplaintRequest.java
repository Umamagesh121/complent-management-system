package com.cms.dto;

import lombok.Data;

@Data
public class ComplaintRequest {

    private String title;

    private String description;

    private String priority;

    private Long categoryId;

    private Long userId;

}