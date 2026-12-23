package com.lawlayui.inventory.sales.application.port.in;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SalesOrderResult(
    String orderId,
    String orderNumber,
    String status,
    BigDecimal totalAmount,
    LocalDateTime createdAt
) {}
