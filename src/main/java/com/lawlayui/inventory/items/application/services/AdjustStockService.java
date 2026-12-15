package com.lawlayui.inventory.items.application.services;

import java.math.BigDecimal;

import com.lawlayui.inventory.items.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.items.application.port.in.AdjustStockUseCase;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.domain.Item;

public class AdjustStockService implements AdjustStockUseCase{
    private ItemRepository itemRepository;

    public AdjustStockService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public void adjustStockTo(String id, BigDecimal countedStock) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("item with id " + id + " not found"));
        
        item.adjustStockTo(countedStock);

        itemRepository.save(item);
    }
}
