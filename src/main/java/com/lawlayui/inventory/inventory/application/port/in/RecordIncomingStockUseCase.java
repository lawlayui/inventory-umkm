package com.lawlayui.inventory.inventory.application.port.in;

public interface RecordIncomingStockUseCase {
    StockMovementResult recordIncomingStock(RecordIncomingStockCommand command);
}
