package com.lawlayui.inventory.catalog.application.port.in;

import java.math.BigDecimal;

public record CreateRecipeCommand(
    String itemId,
    BigDecimal quantityPerUnit
) {}