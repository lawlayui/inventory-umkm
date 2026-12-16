package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;

public record ItemResult(
    String id,
    String name,
    BigDecimal reorderStock,
    BigDecimal currentStock
) {}
