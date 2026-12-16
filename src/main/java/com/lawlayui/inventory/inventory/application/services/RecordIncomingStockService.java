package com.lawlayui.inventory.inventory.application.services;

import com.lawlayui.inventory.inventory.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.inventory.application.port.in.RecordIncomingStockCommand;
import com.lawlayui.inventory.inventory.application.port.in.RecordIncomingStockUseCase;
import com.lawlayui.inventory.inventory.application.port.in.StockMovementResult;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.application.port.out.StockMovementRepository;
import com.lawlayui.inventory.inventory.domain.Item;
import com.lawlayui.inventory.inventory.domain.StockMovement;
import com.lawlayui.inventory.inventory.domain.StockMovement.Type;

public class RecordIncomingStockService implements RecordIncomingStockUseCase{
    private ItemRepository itemRepository;
    private StockMovementRepository stockMovementRepository;

    public RecordIncomingStockService(ItemRepository itemRepository, StockMovementRepository stockMovementRepository) {
        this.itemRepository = itemRepository;
        this.stockMovementRepository = stockMovementRepository;
    }

    @Override
    public StockMovementResult recordIncomingStock(RecordIncomingStockCommand command) {
        Item item = itemRepository.findById(command.itemId())
            .orElseThrow(() -> new ItemNotFoundException("item with id " + command.itemId() + " not found"));
        
        item.recordIncomingStock(command.quantity());

        StockMovement stockMovement = StockMovement.create(
            command.itemId(),
            Type.IN,
            command.quantity(),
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
            stockMovement.getReferenceType(),
            stockMovement.getReferenceId(),
            stockMovement.getNote(),
            stockMovement.getCreatedAt()
        );
    }
}
