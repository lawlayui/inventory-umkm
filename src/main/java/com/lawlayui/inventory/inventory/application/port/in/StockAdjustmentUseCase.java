package com.lawlayui.inventory.inventory.application.port.in;

public interface StockAdjustmentUseCase {
    StockMovementResult adjustStockTo(StockAdjustmentCommand command);
}
