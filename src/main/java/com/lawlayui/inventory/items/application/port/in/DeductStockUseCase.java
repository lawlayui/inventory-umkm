package com.lawlayui.inventory.items.application.port.in;

import java.math.BigDecimal;

public interface DeductStockUseCase {
    void deductStock(String id, BigDecimal quantity);
}
