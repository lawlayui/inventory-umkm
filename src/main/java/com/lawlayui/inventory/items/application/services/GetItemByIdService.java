package com.lawlayui.inventory.items.application.services;

import com.lawlayui.inventory.items.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.items.application.port.in.GetItemByIdUseCase;
import com.lawlayui.inventory.items.application.port.in.ItemDetailResult;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.domain.Item;

public class GetItemByIdService implements GetItemByIdUseCase{
    private ItemRepository itemRepository;

    public GetItemByIdService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public ItemDetailResult getItemById(String id) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("item with id " + id + " not found"));
        
        return new ItemDetailResult(
            item.getId(),
            item.getSku(),
            item.getName(),
            item.getUnit(),
            item.getReorderPoint(),
            item.getCurrentStock(),
            item.getUpdatedAt()
        );
    }
    
}
