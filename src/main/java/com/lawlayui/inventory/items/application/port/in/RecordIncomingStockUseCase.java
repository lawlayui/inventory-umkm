package com.lawlayui.inventory.items.application.port.in;

import java.math.BigDecimal;

public interface RecordIncomingStockUseCase {
    void recordIncomingStock(String id, BigDecimal quantity);
}
