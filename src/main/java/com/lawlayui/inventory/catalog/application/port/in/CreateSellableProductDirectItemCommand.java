package com.lawlayui.inventory.catalog.application.port.in;

import java.math.BigDecimal;

public record CreateSellableProductDirectItemCommand(
    String sku,
    String name,
    BigDecimal price,
    String directItemId,
    Boolean isActive
) {}
