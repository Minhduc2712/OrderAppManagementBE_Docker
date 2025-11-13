package com.microserviceJavaSpringboot.order_service.repository;

import com.microserviceJavaSpringboot.order_service.models.OrderHistory;
import com.microserviceJavaSpringboot.order_service.models.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderHistoryRepository extends JpaRepository<OrderHistory, Long> {
    List<OrderHistory> findByOrderId(Long orderId);
}
