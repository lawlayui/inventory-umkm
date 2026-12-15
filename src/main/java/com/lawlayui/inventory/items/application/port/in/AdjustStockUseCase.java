package com.lawlayui.inventory.items.application.port.in;

import java.math.BigDecimal;

public interface AdjustStockUseCase {
    void adjustStockTo(String id, BigDecimal countedStock);
}
