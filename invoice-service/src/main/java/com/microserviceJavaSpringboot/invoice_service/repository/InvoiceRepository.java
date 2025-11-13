package com.microserviceJavaSpringboot.invoice_service.repository;

import com.microserviceJavaSpringboot.invoice_service.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.Optional;

public interface InvoiceRepository extends
        JpaRepository<Invoice, Long>,
        JpaSpecificationExecutor<Invoice> {

    Optional<Invoice> findByOrderId(String orderId);
}
