package com.microserviceJavaSpringboot.cart_service.repository;

import com.microserviceJavaSpringboot.cart_service.model.Cart;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Short> {
    Page<Cart> findByUserId(Short userId, Pageable pageable);
    Optional<Cart> findByUserId(Short userId);
}