package com.microserviceJavaSpringboot.authentication_service.dto;

import lombok.Data;

@Data
public class AuthUserDto {
    private Long id;
    private String email;
    private String password;
    private String role;
}