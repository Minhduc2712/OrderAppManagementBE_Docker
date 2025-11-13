package com.microserviceJavaSpringboot.invoice_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderId;
    private String paymentId;
    private String method;
    private Long amount;
    private String pdfPath;
    private String status; // CREATED, SENT, FAILED
    private LocalDateTime createdAt;
}