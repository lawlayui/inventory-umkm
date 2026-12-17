package com.lawlayui.inventory.catalog.application.port.in;

import java.math.BigDecimal;

public record CreateSellableProductCommand(
    String sku,
    String name,
    BigDecimal price,
    String fulfillmentyType,
    String directItemId,
    Boolean isActive
) {}
