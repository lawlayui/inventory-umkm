package com.lawlayui.inventory.inventory.application.services;

import java.util.List;

import com.lawlayui.inventory.inventory.application.port.in.GetAllItemUseCase;
import com.lawlayui.inventory.inventory.application.port.in.ItemResult;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.domain.Item;

public class GetAllItemService implements GetAllItemUseCase{
    private ItemRepository itemRepository;

    public GetAllItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<ItemResult> getAllItem(int page, int size, String sortBy, String direction) {
        List<Item> items = itemRepository.findAll(page, size, sortBy, direction);

        return items.stream()
            .map((item) -> {
                return new ItemResult(
                    item.getId(),
                    item.getName(),
                    item.getReorderPoint(),
                    item.getCurrentStock()
                );
            })
            .toList();
    }
}
