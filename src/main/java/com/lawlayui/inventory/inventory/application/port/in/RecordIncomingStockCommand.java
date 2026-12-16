package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;

public record RecordIncomingStockCommand(
    String itemId,
    BigDecimal quantity,
    String referenceType,
    String referenceId,
    String note
) {}
