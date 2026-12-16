package com.lawlayui.inventory.inventory.application.services;

import java.util.List;

import com.lawlayui.inventory.inventory.application.port.in.GetAllStockMovementUseCase;
import com.lawlayui.inventory.inventory.application.port.in.StockMovementResult;
import com.lawlayui.inventory.inventory.application.port.out.StockMovementRepository;
import com.lawlayui.inventory.inventory.domain.StockMovement;

public class GetAllStockMovementService implements GetAllStockMovementUseCase{
    private StockMovementRepository stockMovementRepository;

    public GetAllStockMovementService(StockMovementRepository stockMovementRepository) {
        this.stockMovementRepository = stockMovementRepository;
    }

    @Override
    public List<StockMovementResult> getAllStockMovement(int page, int size, String sortBy, String direction) {
        List<StockMovement> stockMovements = stockMovementRepository.findAll(page, size, sortBy, direction);

        return stockMovements.stream()
            .map((stockMovement) -> {
                return new StockMovementResult(
                    stockMovement.getId(),
                    stockMovement.getItemId(),
                    stockMovement.getType(),
                    stockMovement.getQuantityDelta(),
                    stockMovement.getReferenceType(),
                    stockMovement.getReferenceId(),
                    stockMovement.getNote(),
                    stockMovement.getCreatedAt()
                );
            })
            .toList();
    }
}
