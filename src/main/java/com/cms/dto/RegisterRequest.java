package com.cms.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;

    private String username;

    private String email;

    private String password;

    private Long departmentId;

    private Long roleId;

}