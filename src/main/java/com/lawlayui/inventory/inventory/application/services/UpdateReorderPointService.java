package com.lawlayui.inventory.inventory.application.services;

import java.math.BigDecimal;

import com.lawlayui.inventory.inventory.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.inventory.application.port.in.UpdateReorderPointUseCase;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.domain.Item;

public class UpdateReorderPointService implements UpdateReorderPointUseCase{
    private ItemRepository itemRepository;
    
    public UpdateReorderPointService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void updateReorderPoint(String id, BigDecimal newReorderPoint) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("item with id " + id + " not found"));
        
        item.updateReorderPoint(newReorderPoint);

        itemRepository.save(item);
    }
}
