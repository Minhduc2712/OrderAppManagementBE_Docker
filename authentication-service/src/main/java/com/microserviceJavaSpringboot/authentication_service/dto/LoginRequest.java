package com.microserviceJavaSpringboot.authentication_service.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String identifier;

    private String password;
}
