package com.lawlayui.inventory.items.application.services;

import java.math.BigDecimal;

import com.lawlayui.inventory.items.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.items.application.port.in.RecordIncomingStockUseCase;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.domain.Item;

public class RecordIncomingStockService implements RecordIncomingStockUseCase{
    private ItemRepository itemRepository;

    public RecordIncomingStockService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public void recordIncomingStock(String id, BigDecimal quantity) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("item with id " + id + " not found"));
        
        item.recordIncomingStock(quantity);

        itemRepository.save(item);
    }
}
