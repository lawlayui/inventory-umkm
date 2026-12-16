package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;

public record StockAdjustmentCommand(
    String itemId,
    BigDecimal countedStock,
    String referenceType,
    String referenceId,
    String note
) {}
