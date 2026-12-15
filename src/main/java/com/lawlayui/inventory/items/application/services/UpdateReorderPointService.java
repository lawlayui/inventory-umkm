package com.lawlayui.inventory.items.application.services;

import java.math.BigDecimal;

import com.lawlayui.inventory.items.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.items.application.port.in.UpdateReorderPointUseCase;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.domain.Item;

public class UpdateReorderPointService implements UpdateReorderPointUseCase{
    private ItemRepository itemRepository;
    
    public UpdateReorderPointService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public void updateReorderPoint(String id, BigDecimal newReorderPoint) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("item with id " + id + " not found"));
        
        item.updateReorderPoint(newReorderPoint);

        itemRepository.save(item);
    }
}
