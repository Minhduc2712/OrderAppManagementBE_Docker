package com.microserviceJavaSpringboot.employee_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthUserDto {
    private Short id;
    private String email;
    private String firstName;
    private String lastName;
}
