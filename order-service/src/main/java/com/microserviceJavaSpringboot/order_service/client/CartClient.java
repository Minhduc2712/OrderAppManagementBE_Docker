package com.microserviceJavaSpringboot.order_service.client;

import com.microserviceJavaSpringboot.cart_service.dto.CartItemDTO;
import com.microserviceJavaSpringboot.order_service.dto.CartDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "cart-service")
public interface CartClient {

    @GetMapping("/api/internal/cart/{userId}")
    List<CartDTO> getCartByUserId(@PathVariable("userId") Short userId);
}
