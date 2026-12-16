package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StockMovementResult(
    String id,
    String itemId,
    String type,
    BigDecimal quantityDelta,
    String referenceType,
    String referenceId,
    String note,
    LocalDateTime createdAt
) {}
