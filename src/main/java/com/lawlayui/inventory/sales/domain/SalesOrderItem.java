package com.lawlayui.inventory.sales.domain;

import java.math.BigDecimal;
import java.util.UUID;

public class SalesOrderItem {
    private String id;
    private String orderId;
    private String productId;
    private BigDecimal quantity;
    private BigDecimal unitPrice;

    private SalesOrderItem(
        String id,
        String orderId,
        String productId,
        BigDecimal quantity,
        BigDecimal unitPrice
    ) {
        this.id = id;
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public static SalesOrderItem create(
        String orderId,
        String productId,
        BigDecimal quantity,
        BigDecimal unitPrice
    ) {
        return new SalesOrderItem(
            UUID.randomUUID().toString(),
            orderId,
            productId,
            quantity,
            unitPrice
        );
    }

    public static SalesOrderItem reconstitute(
        String id,
        String orderId,
        String productId,
        BigDecimal quantity,
        BigDecimal unitPrice
    ) {
        return new SalesOrderItem(
            id,
            orderId,
            productId,
            quantity,
            unitPrice
        );
    }

    public String getId() {return id;}
    public String getOrderId() {return orderId;}
    public String getProductId() {return productId;}
    public BigDecimal getQuantity() {return quantity;}
    public BigDecimal getUnitPrice() {return unitPrice;}
}
