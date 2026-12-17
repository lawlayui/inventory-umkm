package com.lawlayui.inventory.catalog.application.port.in;

import java.math.BigDecimal;

public record SellableProductResult(
    String id,
    String sku,
    String name,
    BigDecimal price,
    String fulfillmentType,
    String directItemId,
    Boolean isActive
) {}
