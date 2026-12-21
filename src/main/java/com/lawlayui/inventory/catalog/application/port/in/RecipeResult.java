package com.lawlayui.inventory.catalog.application.port.in;

import java.math.BigDecimal;

public record RecipeResult(
    String id,
    String productId,
    String itemId, 
    BigDecimal quantityPerUnit
) {}
