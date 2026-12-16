package com.lawlayui.inventory.inventory.application.services;

import com.lawlayui.inventory.inventory.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.inventory.application.port.in.GetItemByIdUseCase;
import com.lawlayui.inventory.inventory.application.port.in.ItemDetailResult;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.domain.Item;

public class GetItemByIdService implements GetItemByIdUseCase{
    private ItemRepository itemRepository;

    public GetItemByIdService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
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
