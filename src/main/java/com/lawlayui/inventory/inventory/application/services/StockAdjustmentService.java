package com.lawlayui.inventory.inventory.application.services;

import java.math.BigDecimal;

import com.lawlayui.inventory.inventory.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.inventory.application.port.in.StockAdjustmentCommand;
import com.lawlayui.inventory.inventory.application.port.in.StockAdjustmentUseCase;
import com.lawlayui.inventory.inventory.application.port.in.StockMovementResult;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.application.port.out.StockMovementRepository;
import com.lawlayui.inventory.inventory.domain.Item;
import com.lawlayui.inventory.inventory.domain.StockMovement;
import com.lawlayui.inventory.inventory.domain.StockMovement.Type;

public class StockAdjustmentService implements StockAdjustmentUseCase{
    private ItemRepository itemRepository;
    private StockMovementRepository stockMovementRepository;

    public StockAdjustmentService(ItemRepository itemRepository, StockMovementRepository stockMovementRepository) {
        this.itemRepository = itemRepository;
        this.stockMovementRepository = stockMovementRepository;
    }

    @Override
    public StockMovementResult adjustStockTo(StockAdjustmentCommand command) {
        Item item = itemRepository.findById(command.itemId())
            .orElseThrow(() -> new ItemNotFoundException("item with id " + command.itemId() + " not found"));
        
        BigDecimal delta = item.adjustStockTo(command.countedStock());

        StockMovement stockMovement = StockMovement.create(
            command.itemId(),
            Type.ADJUSTMENT,
            delta,
            command.referenceType(),
            command.referenceId(),
            command.note()
        );

        itemRepository.save(item);
        stockMovementRepository.save(stockMovement);

        return new StockMovementResult(
            stockMovement.getId(),
            stockMovement.getItemId(),
            stockMovement.getType(),
            stockMovement.getQuantityDelta(),
            command.referenceType(),
            command.referenceId(),
            command.note(),
            stockMovement.getCreatedAt()
        );
    }
}
