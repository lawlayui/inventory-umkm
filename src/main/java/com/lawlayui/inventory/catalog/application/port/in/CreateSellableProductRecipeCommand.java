package com.lawlayui.inventory.catalog.application.port.in;

import java.math.BigDecimal;

public record CreateSellableProductRecipeCommand(
    String sku,
    String name,
    BigDecimal price,
    Boolean isActive
) {}
