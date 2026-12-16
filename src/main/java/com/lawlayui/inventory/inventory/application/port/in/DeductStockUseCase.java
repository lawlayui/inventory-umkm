package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;

public interface DeductStockUseCase {
    void deductStock(String id, BigDecimal quantity);
}
