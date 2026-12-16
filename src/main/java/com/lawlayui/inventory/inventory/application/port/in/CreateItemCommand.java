package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;

public record CreateItemCommand(
    String sku,
    String name,
    String unit,
    BigDecimal reorderPoint,
    BigDecimal currentStock
) {}
