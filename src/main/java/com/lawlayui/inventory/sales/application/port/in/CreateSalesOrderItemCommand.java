package com.lawlayui.inventory.sales.application.port.in;

import java.math.BigDecimal;

public record CreateSalesOrderItemCommand(
    String productId,
    BigDecimal quantity
) {}
