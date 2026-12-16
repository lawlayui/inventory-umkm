package com.lawlayui.inventory.inventory.application.port.in;

import java.util.List;

public interface GetAllStockMovementUseCase {
    List<StockMovementResult> getAllStockMovement(int page, int size, String sortBy, String direction);
}
