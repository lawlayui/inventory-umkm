package com.lawlayui.inventory.items.application.services;

import java.math.BigDecimal;

import com.lawlayui.inventory.items.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.items.application.port.in.DeductStockUseCase;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.domain.Item;

public class DeductStockService implements DeductStockUseCase{
    private ItemRepository itemRepository;

    public DeductStockService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public void deductStock(String id, BigDecimal quantity) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("item with id " + id + " not found"));
        
        item.deductStock(quantity);

        itemRepository.save(item);
    }
}
