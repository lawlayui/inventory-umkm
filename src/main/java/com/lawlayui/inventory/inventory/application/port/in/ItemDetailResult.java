package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ItemDetailResult(
    String id,
    String sku,
    String name,
    String unit,
    BigDecimal reorderPoint,
    BigDecimal currentStock,
    LocalDateTime updatedAt
) {}
