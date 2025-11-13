package com.microserviceJavaSpringboot.order_service.client;

import com.microserviceJavaSpringboot.order_service.dto.UserDTO;
import com.microserviceJavaSpringboot.order_service.dto.ResponseObject;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service")
public interface UserClient {

    @GetMapping("/api/internal/users-service/{id}")
    UserDTO getUserById(@PathVariable("id") Short id);

}
