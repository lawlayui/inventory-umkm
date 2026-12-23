package com.lawlayui.inventory.sales.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class SalesOrder {
    public enum Status {
        COMPLETED,
        CANCELLED
    }

    private String id;
    private String orderNumber;
    private Status status;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;

    private SalesOrder(
        String id,
        String orderNumber,
        Status status,
        BigDecimal totalAmount,
        LocalDateTime createdAt
    ) {
       this.id = id;
       this.orderNumber = orderNumber;
       this.status = status;
       this.totalAmount = totalAmount; 
       this.createdAt = createdAt;
    }

    public static SalesOrder create(
        String orderNumber,
        String status,
        BigDecimal totalAmount
    ) {
        return new SalesOrder(
            UUID.randomUUID().toString(),
            orderNumber,
            status.equals(Status.COMPLETED.name()) ? Status.COMPLETED : Status.CANCELLED,
            totalAmount,
            LocalDateTime.now()
        );
    }

    public static SalesOrder reconstitute(
        String id,
        String orderNumber,
        String status,
        BigDecimal totalAmount,
        LocalDateTime createdAt
    ) {
        return new SalesOrder(
            id,
            orderNumber,
            status.equals(Status.COMPLETED.name()) ? Status.COMPLETED : Status.CANCELLED,
            totalAmount,
            LocalDateTime.now()
        );
    }
    public String getId() {return id;}
    public String getOrderNumber() {return orderNumber;}
    public String getStatus() {return status.name();}
    public BigDecimal getTotalAmount() {return totalAmount;}
    public LocalDateTime getCreatedAt() {return createdAt;};
}
