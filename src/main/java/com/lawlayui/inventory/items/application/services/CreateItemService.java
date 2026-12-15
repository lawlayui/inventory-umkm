package com.lawlayui.inventory.items.application.services;

import com.lawlayui.inventory.items.application.port.in.CreateItemCommand;
import com.lawlayui.inventory.items.application.port.in.CreateItemUseCase;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.domain.Item;

public class CreateItemService implements CreateItemUseCase{
    private ItemRepository itemRepository;
    
    public CreateItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public String createItem(CreateItemCommand command) {
        Item item = Item.create(
            command.sku(),
            command.name(),
            command.unit(),
            command.reorderPoint(),
            command.currentStock()
        );

        itemRepository.save(item);

        return item.getId();
    }
}
